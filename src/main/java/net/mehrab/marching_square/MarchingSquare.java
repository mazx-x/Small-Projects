package net.mehrab.marching_square;

import net.mehrab.Math.MUtils;
import net.mehrab.Math.Vector2;
import net.mehrab.inputs.KeyBoardInputHandler;

import java.awt.*;
import java.awt.event.KeyEvent;

public class MarchingSquare {

    private int res;
    private float[][] field;
    private int cols;
    private int rows;

    public MarchingSquare(int res, float[][] field, int cols, int rows) {
        this.res = res;
        this.field = field;
        this.cols = cols;
        this.rows = rows;
    }

    public void update(KeyBoardInputHandler keyHandler) {
        if (keyHandler.isKeyDown(KeyEvent.VK_E)) {
            for (int i = 0; i < cols; i++) {
                for (int j = 0; j < rows; j++) {
                    field[i][j] = MUtils.getNextInt(0, 2);
                }
            }
        }

    }

    public void draw(Graphics2D g) {

        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
//                field[i][j] = MUtils.getNextInt(0,2);
                if (field[i][j] == 1) {
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(Color.BLACK);
                }
//                g.fillRect(i * res,j * res ,res,res);


            }
        }


        for (int i = 0; i < cols - 1; i++) {
            for (int j = 0; j < rows - 1; j++) {
                float x = i * res;
                float y = j * res;

                Vector2 a = new Vector2(x + res * 0.5f, y);
                Vector2 b = new Vector2(x + res, y + res * 0.5f);
                Vector2 c = new Vector2(x + res * 0.5f, y + res);
                Vector2 d = new Vector2(x, y + res * 0.5f);

                g.setColor(Color.white);


                int state = getState(
                        (int) field[i][j],
                        (int) field[i + 1][j],
                        (int) field[i + 1][j + 1],
                        (int) field[i][j + 1]
                );

                switch (state) {
                    case 1:
                        drawLine(c, d, g);
                        break;
                    case 2:
                        drawLine(b, c, g);
                        break;
                    case 3:
                        drawLine(b, d, g);
                        break;
                    case 4:
                        drawLine(a, b, g);
                        break;
                    case 5:
                        drawLine(a, d, g);
                        drawLine(b, c, g);
                        break;
                    case 6:
                        drawLine(a, c, g);
                        break;
                    case 7:
                        drawLine(a, d, g);
                        break;
                    case 8:
                        drawLine(a, d, g);
                        break;
                    case 9:
                        drawLine(a, c, g);
                        break;
                    case 10:
                        drawLine(a, b, g);
                        drawLine(c, d, g);
                        break;
                    case 11:
                        drawLine(a, b, g);
                        break;
                    case 12:
                        drawLine(b, d, g);
                        break;
                    case 13:
                        drawLine(b, c, g);
                        break;
                    case 14:
                        drawLine(c, d, g);
                        break;
                }

            }
        }
    }

    private void drawLine(Vector2 a, Vector2 b, Graphics2D g) {
        g.drawLine((int) a.x, (int) a.y, (int) b.x, (int) b.y);
    }

    private int getState(int a, int b, int c, int d) {
        return a * 8 + b * 4 + c * 2 + d;
    }


}
