package net.mehrab.zombieGame;

import net.mehrab.Game.Game;
import net.mehrab.Math.Vector2;
import net.mehrab.inputs.KeyBoardInputHandler;
import net.mehrab.inputs.MouseInputHandler;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Player extends Entity{

    private KeyBoardInputHandler keyHandler;
    private MouseInputHandler mouseHandler;
    private Game game;
    private final float MAX_SPEED = 5;
    private final float STEER_FORCE = 0.2f;
    private final float friction = 1 - 0.1f;


    public Player(float x, float y, KeyBoardInputHandler keyHandler, MouseInputHandler mouseHandler, Game game) {
        super(x, y);
        dir = new Vector2(0,1);
        size = 25;
        this.keyHandler = keyHandler;
        this.mouseHandler = mouseHandler;
        this.game = game;
        this.acc = new Vector2(0,0);
        this.vel = new Vector2(0,0);
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(Color.GREEN);
        g.fillOval((int) (pos.x - ((float) size /2)), (int) (pos.y - ((float) size /2)), size, size);
        showVec(g);
    }

    @Override
    public void update(double dt) {
        handleInput();
        acc.mult(0); // Reset acceleration

        if (keyHandler.isKeyDown(KeyEvent.VK_W)){
            acc.y = -STEER_FORCE;
        }
        if (keyHandler.isKeyDown(KeyEvent.VK_S)){
            acc.y = STEER_FORCE;
        }
        if (keyHandler.isKeyDown(KeyEvent.VK_A)){
            acc.x = -STEER_FORCE;
        }
        if (keyHandler.isKeyDown(KeyEvent.VK_D)){
            acc.x = STEER_FORCE;
        }

        vel.add(acc);
        vel.mult((float) dt);
        vel.mult(friction);
        vel.limit(MAX_SPEED); // Limit the velocity to max speed

        pos.add(vel);
    }

    @Override
    public void showHealth(Graphics2D g) {
        g.setColor(Color.gray);
        g.fillRect((int) pos.x, (int) (pos.y - 10), 10, 10);
    }

    private void handleInput(){
        int mx = mouseHandler.mx;
        int my = mouseHandler.my;
        int mouseButton = mouseHandler.buttonClicked;

        if (mouseHandler.clicked){
            Vector2 mousePos = new Vector2(mouseHandler.mx, mouseHandler.my);
            Vector2 direction = Vector2.sub(mousePos, pos);
            float angle = direction.heading();
            var dir = new Vector2((float) Math.cos(angle), (float) Math.sin(angle));
            game.addBullet(new Bullet(pos.x,pos.y,dir));

        }
    }

    void showVec(Graphics2D g){
        Vector2 mousePos = new Vector2(mouseHandler.mx, mouseHandler.my);
        Vector2 direction = Vector2.sub(mousePos, pos);
        float angle = direction.heading();

        g.setColor(Color.orange);
        g.translate((int)pos.x, (int)pos.y);
        g.rotate(angle);
        g.drawLine(0, 0, size, 0);
        g.rotate(-angle);
        g.translate(-(int)pos.x, -(int)pos.y);
    }


}
