package net.mehrab.zombieGame;

import net.mehrab.Math.Vector2;

import java.awt.*;

public class Zombie extends Entity{

    public Zombie(float x, float y) {
        super(x, y);
        size = 35;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(Color.RED);
        g.fillOval((int) (pos.x - ((float) size /2)), (int) (pos.y - ((float) size /2)), size, size);
    }

    @Override
    public void update(double dt) {

    }

    @Override
    public void showHealth(Graphics2D g) {

    }
}
