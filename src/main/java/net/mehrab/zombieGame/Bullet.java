package net.mehrab.zombieGame;

import net.mehrab.Math.Vector2;

import java.awt.*;

public class Bullet extends Entity{

    private Vector2 dir;
    public int lifetime = 100;

    private int speed = 1;


    public Bullet(float x, float y,Vector2 dir) {
        super(x, y);
        this.dir = dir;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(Color.cyan);
        g.fillOval((int) pos.x,(int) pos.y,10,10);
    }

    @Override
    public void update(double dt) {
        acc.mult(0);
        if (lifetime <= 0){
            return;
        }
        lifetime--;

        dir.mult(speed);
        acc.add(dir);
        vel.add(acc);
        pos.add(vel);

    }

    @Override
    public void showHealth(Graphics2D g) {

    }
}
