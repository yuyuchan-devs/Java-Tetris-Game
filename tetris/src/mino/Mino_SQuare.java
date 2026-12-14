package mino;

import java.awt.*;

public class Mino_SQuare extends Mino {
     public Mino_SQuare() {
        create(Color.BLUE);
    }

    @Override 
    public void setXY(int  x, int y) {
        b[0].x = x;
        b[0].y = y;
        b[1].x = b[0].x + Blocks.SIZE;
        b[1].y = b[0].y;
        b[2].x = b[0].x;
        b[2].y = b[0].y + Blocks.SIZE;
        b[3].x = b[0].x + Blocks.SIZE;
        b[3].y = b[0].y + Blocks.SIZE;
    }
}
