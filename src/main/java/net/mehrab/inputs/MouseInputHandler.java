package net.mehrab.inputs;

import net.mehrab.Game.Game;

import java.awt.event.*;

public class MouseInputHandler implements MouseListener, MouseMotionListener, MouseWheelListener {

    public int mx = 0;
    public int my = 0;

    public boolean clicked = false;
    public boolean isDragging = false;
    public int buttonClicked = 0;

    private Game game;


    public MouseInputHandler(Game game) {
        this.game = game;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        clicked = true;
        buttonClicked = e.getButton();
        mx = e.getX();
        my = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        clicked = false;
        isDragging = false;
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        isDragging = true;
        mx = e.getX();
        my = e.getY();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mx = e.getX();
        my = e.getY();
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {

    }
}
