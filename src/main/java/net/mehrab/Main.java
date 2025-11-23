package net.mehrab;

import net.mehrab.Game.Game;

import javax.swing.*;

public class Main {
    static void main() {
        System.setProperty("sun.java2d.opengl", "true");
        SwingUtilities.invokeLater(() -> {
            Game game = new Game();
            game.start();
        });

    }
}
