package game;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import mino.*;

public class PlayManager {
    // Main Play Area
    final int WIDTH = 360;
    final int HEIGHT = 600;
    public static int left_x;
    public static int right_x;
    public static int top_y;
    public static int bottom_y;

    Mino currentMino;
    final int MINO_START_X;
    final int MINO_START_Y;
    Mino nextMino;
    final int NEXTMINO_X;
    final int NEXTMINO_Y;
    public static ArrayList<Blocks> staticBlocks = new ArrayList<>();

    public static int dropInterval = 60;
    boolean gameOver;

    boolean effectCounterOn;
    int effectCounter;
    ArrayList<Integer> effectY = new ArrayList<>();

    //score and level variables
    int score;
    int level = 1;
    int lines;


    public PlayManager() {
        left_x = (GamePanel.WIDTH/2) - (WIDTH/2);
        right_x = left_x + WIDTH;
        top_y = 50;
        bottom_y = top_y + HEIGHT;

        MINO_START_X = left_x + (WIDTH/2) - Blocks.SIZE;
        MINO_START_Y = top_y + Blocks.SIZE;

        NEXTMINO_X = right_x + 175;
        NEXTMINO_Y = top_y + 500;

        currentMino = pickMino();
        currentMino.setXY(MINO_START_X, MINO_START_Y);

        nextMino = pickMino();
        nextMino.setXY(NEXTMINO_X, NEXTMINO_Y);

    }
    private Mino pickMino() {

        Mino mino = null;
        int random = new Random().nextInt(7);
        switch(random) {
            case 0: mino = new Mino_L1(); break;
            case 1: mino = new Mino_L2(); break;
            case 2: mino = new Mino_Bar(); break;
            case 3: mino = new Mino_T(); break;
            case 4: mino = new Mino_SQuare(); break;
            case 5: mino = new Mino_Z1(); break;
            case 6: mino = new Mino_Z2(); break;
        }
        return mino;
    }

    public void update() {
        if(currentMino.active == false) {
            staticBlocks.add(currentMino.b[0]);
            staticBlocks.add(currentMino.b[1]);
            staticBlocks.add(currentMino.b[2]);
            staticBlocks.add(currentMino.b[3]);

            // Check if the game is over
            if(currentMino.b[0].y == MINO_START_Y && currentMino.b[0].x == MINO_START_X) {
                gameOver = true;
                GamePanel.se.play(1, false);    
            }


            currentMino.deactivating = false;
            currentMino = nextMino;
            currentMino.setXY(MINO_START_X, MINO_START_Y);
            nextMino = pickMino();
            nextMino.setXY(NEXTMINO_X, NEXTMINO_Y);

            checkDelete();
        }
       else {
            currentMino.update();
        }
    }

    private void checkDelete() {
        // Check if any rows are complete and remove them 
        int x = left_x;
        int y = top_y;
        int blockCount = 0;
        int lineCount = 0;

        while(x < right_x && y < bottom_y) {

             for(int i = 0; i < staticBlocks.size(); i++) {
                if(staticBlocks.get(i).x == x && staticBlocks.get(i).y == y) {
                    blockCount++;
                }
             }
            x += Blocks.SIZE;

           
            

            if(x == right_x) {

                if(blockCount == 12) {
                    effectCounterOn = true;
                    effectY.add(y);
                    for(int i =  staticBlocks.size() - 1; i >= 0; i--) {
                        if(staticBlocks.get(i).y == y) {
                            staticBlocks.remove(i);
                        }
                    }

                    lineCount++;
                    lines++;
                    //Drop speed increases by the level
                    if(lines % 10 == 0 && dropInterval > 1) {
                        GamePanel.se.play(3, false);
                        level++;
                        if(dropInterval > 10) dropInterval -= 10;
                        else dropInterval--;
                    }

                    for(int j = 0; j < staticBlocks.size(); j++) {
                        if(staticBlocks.get(j).y < y) {
                            staticBlocks.get(j).y += Blocks.SIZE;
                        }
                    }
                }


                blockCount = 0;
                x = left_x;
                y += Blocks.SIZE;
            }
        }

        if(lineCount > 0) {
          int singleLineScore = 10 * level;
          GamePanel.se.play(2, false);
          score += singleLineScore * lineCount;
        }
    }



    public void draw(Graphics2D g2) {
        //Drawing the playing Area
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(4f));
        g2.drawRect(left_x-4,top_y-4, WIDTH+8, HEIGHT+8);
       
        //next block frame
        int x = right_x + 100;
    int y = bottom_y - 200;
    g2.drawRect(x,y,200,200);
    g2.setFont(new Font("Arial", Font.PLAIN, 25));
    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    g2.drawString("NEXT BLOCK", x+20, y+45);

    //drawing the currentMino
    if(currentMino != null) {
        currentMino.draw(g2);
    }

    //drawing the nextMino
    nextMino.draw(g2);

    //drawing the static blocks
    for(int i = 0; i < staticBlocks.size(); i++) {
        staticBlocks.get(i).draw(g2);
    }



//drawing Paused text
    g2.setColor(Color.gray);
    g2.setFont(g2.getFont().deriveFont(Font.BOLD, 50f));
    if(gameOver) {
        x = left_x + 70;
        y = top_y + 320;
        g2.drawString("GAME OVER", x, y);
    }
    else if(KeyHandler.pausePressed) {
        x = left_x + 70;
        y = top_y + 320;
        g2.drawString("PAUSED", x, y);
    }
    else if(KeyHandler.pausePressed) {
        x = left_x + 70;
        y = top_y + 320;
        g2.drawString("PAUSED", x, y);
    }

    

    //draw the effect of deleting a row
    if(effectCounterOn) {
        effectCounter++;
        g2.setColor(Color.red);
        for(int i = 0; i < effectY.size(); i++) {
            g2.fillRect(left_x, effectY.get(i), WIDTH, Blocks.SIZE);
        }

        if(effectCounter == 12) {
            effectCounter = 0;
            effectCounterOn = false;
            effectY.clear();
        }

    }

    //drawing game title
    x = 35;
    y = top_y + 320;
    g2.setColor(Color.white);
    g2.setFont(new Font("TImes New Roman", Font.ITALIC, 60));
    g2.drawString("TETRIS", x, y);

    //drawing score and level
    g2.drawRect(right_x + 100, top_y, 250, 300);
    g2.setFont(new Font("TImes New Roman", Font.BOLD, 30));

    x = right_x + 140;
    y = top_y + 90;
    g2.drawString("LEVEL: " + level, x, y);
    y += 70;
    g2.drawString("LINES: " + lines, x, y);
    y += 70;
    g2.drawString("SCORE: " + score, x, y);



}
}