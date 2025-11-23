package net.mehrab.Game;

import net.mehrab.GameOfLifeSim.GameOfLifeSim;
import net.mehrab.inputs.KeyBoardInputHandler;
import net.mehrab.inputs.MouseInputHandler;
import net.mehrab.zombieGame.Bullet;
import net.mehrab.zombieGame.Player;
import net.mehrab.zombieGame.Zombie;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static net.mehrab.Game.GameConstants.OPTIMAL_TIME;

public class Game extends JPanel implements Runnable {

    private Graphics2D g;
    private boolean gameRunning = true;
    private Thread gameLoop;

    private JFrame gameFrame;

    private KeyBoardInputHandler keyHandler;
    private MouseInputHandler mouseHandler;

    private Player player;
    private Zombie zombie;

    private ArrayList<Bullet> bullets;


    private void init() {
        gameFrame = new JFrame();
        keyHandler = new KeyBoardInputHandler();
        mouseHandler = new MouseInputHandler(this);

        player = new Player(100,100,keyHandler,mouseHandler,this);
        zombie = new Zombie(200,200);

        bullets = new ArrayList<>();



    }

    public Game() {
        init();

        setPreferredSize(new Dimension(GameConstants.WINDOW_WIDTH, GameConstants.WINDOW_HEIGHT));
        setBackground(Color.DARK_GRAY);

        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameFrame.setResizable(false);
        gameFrame.add(this);
        gameFrame.pack();
        gameFrame.setLocationRelativeTo(null);
    }


    public void start() {

        addKeyListener(keyHandler);
        addMouseListener(mouseHandler);
        addMouseWheelListener(mouseHandler);
        addMouseMotionListener(mouseHandler);
        setFocusable(true);
        requestFocus();

        gameFrame.setVisible(true);

        gameLoop = new Thread(this);
        gameLoop.start();
    }

    @Override
    public void run() {
        long lastLoopTime = System.nanoTime();

        while (gameRunning) {
            long now = System.nanoTime();
            long updateLength = now - lastLoopTime;
            lastLoopTime = now;
            double delta = updateLength / ((double) OPTIMAL_TIME);

            // Update GameOfLifeSim at a controlled speed


            update(delta); // This update is for other game elements if any

            repaint();

            // Control frame rate
            try {
                long gameTime = System.nanoTime() - now;
                long sleepTime = (OPTIMAL_TIME - gameTime) / 1000000;
                if (sleepTime > 0) {
                    Thread.sleep(sleepTime);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void update(double dt) {
        player.update(dt);
        zombie.update(dt);
        bullets.removeIf(b -> b.lifetime <= 0);
        for (Bullet b : bullets){
            b.update(dt);
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        g = (Graphics2D) graphics;
        super.paintComponent(g);

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


        player.draw(g);
        zombie.draw(g);

        for (Bullet bullet : bullets) {
            bullet.draw(g);
        }

        g.dispose();

    }

    public void addBullet(Bullet bullet){
        bullets.add(bullet);
    }

}
