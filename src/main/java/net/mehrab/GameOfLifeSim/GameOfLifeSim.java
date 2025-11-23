package net.mehrab.GameOfLifeSim;

import net.mehrab.Math.Vector2;
import net.mehrab.inputs.KeyBoardInputHandler;
import net.mehrab.inputs.MouseInputHandler;

import java.awt.*;
import java.awt.event.KeyEvent;

public class GameOfLifeSim {
    private class Cell{
        private Vector2 pos;
        private boolean alive;
        private int i,j;

        public Cell(int j, int i, boolean alive, Vector2 pos) {
            this.j = j;
            this.i = i;
            this.alive = alive;
            this.pos = pos;
        }

    }

    private int rows,cols;
    private int res;
    private int res_size;
    private Cell[][] cells;
    private boolean isRunning;

    private final int RIGHT_MOUSE_BUTTON = 3;
    private final int LEFT_MOUSE_BUTTON = 1;

    private MouseInputHandler mouseHandler;
    private KeyBoardInputHandler keyHandler;

    /*
        todo:Need this code in update loop

        private long lastSimUpdateTime = 0;
        private long simulationDelay = 100 * 1000000; // Default 100ms in nanoseconds


        if (now - lastSimUpdateTime >= simulationDelay) {
                    gameOfLifeSim.updateSimulation(); // Call a new method for simulation logic
                    lastSimUpdateTime = now;
        }

     */



    public GameOfLifeSim(int width, int height, int res, MouseInputHandler mouseHandler, KeyBoardInputHandler keyHandler) {
        this.rows = width / res;
        this.cols = height / res;
        this.res = res;
        this.res_size = res - 1;
        this.mouseHandler = mouseHandler;
        this.keyHandler = keyHandler;
        this.isRunning = false;
        cells = new Cell[rows][cols];
        initCells();
    }

    private void initCells() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                cells[i][j] = new Cell(i,j,false,new Vector2(i * res,j * res));
            }
        }
    }

    public void draw(Graphics2D g){

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (cells[i][j].alive){
                    g.setColor(Color.WHITE);

                }else {
                    g.setColor(Color.BLACK);
                }
                g.fillRect((int) cells[i][j].pos.x, (int) cells[i][j].pos.y,res_size,res_size);

            }
        }

        g.setColor(Color.black);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                g.drawRect(i * res, j * res, res, res);
            }
        }

        if (!isRunning){
            g.setColor(Color.orange);
            g.drawString("PAUSED", 20, 20);
        }

        update(g);


    }

    public void update(Graphics2D g){
        handleInput();

    }

    public void updateSimulation() {
        if (!isRunning) {
            return;
        }

        boolean[][] nextGenerationState = new boolean[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int neighborCount = countNeighbors(i,j);
                boolean isAlive = cells[i][j].alive;

                if (isAlive && (neighborCount < 2 || neighborCount > 3)) {
                    nextGenerationState[i][j] = false; // Die
                } else if (!isAlive && neighborCount == 3) {
                    nextGenerationState[i][j] = true; // Become alive
                } else {
                    nextGenerationState[i][j] = isAlive; // Stay the same
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                cells[i][j].alive = nextGenerationState[i][j];
            }
        }
    }

    private void handleInput() {
        int mx = mouseHandler.mx;
        int my = mouseHandler.my;
        int mouseButton = mouseHandler.buttonClicked;

        if (mouseHandler.clicked) {
            if (mouseButton == RIGHT_MOUSE_BUTTON) {
                isRunning = !isRunning;
            } else if (mouseButton == LEFT_MOUSE_BUTTON && !isRunning) {
                int clickedRow = (mx / res);
                int clickedCol = (my / res);

                if (clickedRow >= 0 && clickedRow < rows && clickedCol >= 0 && clickedCol < cols) {
                    cells[clickedRow][clickedCol].alive = !cells[clickedRow][clickedCol].alive;
                }
            }
            mouseHandler.clicked = false; // Consume the click
        } else if (mouseHandler.isDragging && mouseButton == LEFT_MOUSE_BUTTON && !isRunning) {
            int draggedRow = (mx / res);
            int draggedCol = (my / res);

            if (draggedRow >= 0 && draggedRow < rows && draggedCol >= 0 && draggedCol < cols) {
                cells[draggedRow][draggedCol].alive = true; // Set cell to alive when dragging
            }
        }

    }


    public int countNeighbors(int clickedRow, int clickedCol) {
        int aliveNeighbors = 0;

        // Outer loop iterates through rows relative to the current cell (from x-1 to x+1)
        for (int i = clickedRow - 1; i <= clickedRow + 1; i++) {
            // Inner loop iterates through columns relative to the current cell (from y-1 to y+1)
            for (int j = clickedCol - 1; j <= clickedCol + 1; j++) {

                // 1. Check if the neighbor coordinates (i, j) are within the grid bounds
                if (i >= 0 && i < rows && j >= 0 && j < cols) {

                    // 2. Check if the cell is not the center cell itself
                    if (i != clickedRow || j != clickedCol) {
                        // If it's within bounds and not the center, check if it's alive (e.g., value 1)
                        if (cells[i][j].alive) {
                            aliveNeighbors++;
                        }
                    }
                }
            }
        }
        return aliveNeighbors;
    }



}