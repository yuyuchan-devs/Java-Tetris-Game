package mino;

import game.KeyHandler;
import game.PlayManager;
import java.awt.*;
public class Mino {
    public Blocks b[] = new Blocks[4];
    public Blocks tempB[] = new Blocks[4];
    int autoDropCounter = 0;
    public int direction = 1;
    boolean leftCollision, rightCollision, bottomCollision;
    public boolean active = true;
    public boolean deactivating;
    int deactivationCounter = 0;


    public void create(Color c) {
        b[0] = new Blocks(c);
        b[1] = new Blocks(c);
        b[2]= new Blocks(c);
        b[3] = new Blocks(c);
         tempB[0] = new Blocks(c);
        tempB[1] = new Blocks(c);
        tempB[2]= new Blocks(c);
        tempB[3] = new Blocks(c);
    }

    public void setXY(int x, int y) {}
    public void updateXY(int direction) {
        checkRotationCollision();
        if(!leftCollision && !rightCollision && !bottomCollision) { 
        this.direction = direction;
        b[0].x = tempB[0].x;
        b[0].y = tempB[0].y;
        b[1].x = tempB[1].x;
        b[1].y = tempB[1].y;
        b[2].x = tempB[2].x;
        b[2].y = tempB[2].y;
        b[3].x = tempB[3].x;
        b[3].y = tempB[3].y;
    }
    }
    public void getdirection1() {}
        public void getdirection2() {}
        public void getdirection3() {}
        public void getdirection4() {}
        
    public void checkMovementCollision() {
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        checkStaticCollision();

        for(int i = 0; i < b.length; i++) {
            if(b[i].x == PlayManager.left_x) {
                leftCollision = true;
            }
            if(b[i].x + Blocks.SIZE == PlayManager.right_x) {
                rightCollision = true;
            }
            if(b[i].y + Blocks.SIZE == PlayManager.bottom_y) {
                bottomCollision = true;
            }
        }
    }
    public void checkRotationCollision() {
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        checkStaticCollision();

        for(int i = 0; i < b.length; i++) {
            if(tempB[i].x < PlayManager.left_x) {
                leftCollision = true;
            }
            if(tempB[i].x + Blocks.SIZE > PlayManager.right_x) {
                rightCollision = true;
            }
            if(tempB[i].y + Blocks.SIZE > PlayManager.bottom_y) {
                bottomCollision = true;
            }
        }
    }

    public void checkStaticCollision() {
        for(int i = 0; i < PlayManager.staticBlocks.size(); i++) {
            int targetX = PlayManager.staticBlocks.get(i).x;
            int targetY = PlayManager.staticBlocks.get(i).y;

            for(int j = 0; j < b.length; j++) {
                if(b[j].y + Blocks.SIZE == targetY && b[j].x == targetX) {
                    bottomCollision = true;
                }
                if(b[j].x - Blocks.SIZE == targetX && b[j].y == targetY) {
                    leftCollision = true;
                }
                if(b[j].x + Blocks.SIZE == targetX && b[j].y == targetY) {
                    rightCollision = true;
                }
            }
        }
    }

    public void update() {
        if(deactivating) {
            deactivating();
           
        }
        if(!KeyHandler.pausePressed) {
            if(KeyHandler.upPressed) {
                switch(direction) {
                    case 1 : getdirection2(); break;
                    case 2 : getdirection3(); break;
                    case 3 : getdirection4(); break;
                    case 4 : getdirection1(); break;
                }
                KeyHandler.upPressed = false;
            }

            checkMovementCollision();

            if(KeyHandler.downPressed) {
                if(!bottomCollision) {
           b[0].y += Blocks.SIZE;
            b[1].y += Blocks.SIZE;
            b[2].y += Blocks.SIZE;
            b[3].y += Blocks.SIZE; 

            autoDropCounter = 0;
                }
            KeyHandler.downPressed = false;
            }
            if(KeyHandler.leftPressed) {
                if(!leftCollision) {
                 b[0].x -= Blocks.SIZE;
            b[1].x -= Blocks.SIZE;
            b[2].x -= Blocks.SIZE;
            b[3].x -= Blocks.SIZE; 
                      }

            KeyHandler.leftPressed = false;
            }
            if(KeyHandler.rigthPressed) {
                if(!rightCollision) {
                 b[0].x += Blocks.SIZE;
            b[1].x += Blocks.SIZE;
            b[2].x += Blocks.SIZE;
            b[3].x += Blocks.SIZE;
                }

            KeyHandler.rigthPressed = false;
            }

            if(bottomCollision) {
                deactivating = true;
            } else {
               autoDropCounter++;
        if(autoDropCounter == PlayManager.dropInterval) {
            b[0].y += Blocks.SIZE;
            b[1].y += Blocks.SIZE;
            b[2].y += Blocks.SIZE;
            b[3].y += Blocks.SIZE;
            autoDropCounter = 0;
            }

        }
    }
}

        public void deactivating() {
            deactivationCounter++;   
            if(deactivationCounter == 45) {
                deactivationCounter = 0;
                checkMovementCollision();
                if(bottomCollision) {
                    active = false;
                }
            }
    }
    public void draw(Graphics2D g2) {

        int margin = 2;
         g2.setColor(b[0].c);
         g2.fillRect(b[0].x + margin, b[0].y + margin, Blocks.SIZE - (2 * margin), Blocks.SIZE - (2 * margin));
             g2.fillRect(b[1].x + margin, b[1].y + margin, Blocks.SIZE - (2 * margin), Blocks.SIZE - (2 * margin));
            g2.fillRect(b[2].x + margin, b[2].y + margin, Blocks.SIZE - (2 * margin), Blocks.SIZE - (2 * margin));
            g2.fillRect(b[3].x + margin, b[3].y + margin, Blocks.SIZE - (2 * margin), Blocks.SIZE - (2 * margin));

    }

}
