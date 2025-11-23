package net.mehrab.zombieGame;

import net.mehrab.Math.Vector2;

import java.awt.*;

public abstract class Entity {

    protected Vector2 pos;
    protected Vector2 acc;
    protected Vector2 vel;
    protected Vector2 dir;
    protected int size = 10;
//    protected Game game;

    public Entity(float x, float y){
        this.pos = new Vector2(x,y);
        this.dir = new Vector2(0,1);
        this.acc = new Vector2(0,0);
        this.vel = new Vector2(0,0);
    }



    public abstract void draw(Graphics2D g);
    public abstract void update(double dt);
    public abstract void showHealth(Graphics2D g);

}
