package net.mehrab.Math;

import java.util.Random;

public class MUtils {

    private static Random random;

    public static float round(float num, int precision) {
        int factor = (int) Math.pow(10, precision);
        return (float) Math.round(num * factor) / factor;
    }

    public static long getRandom() {
        random = new Random();
        return random.nextLong();
    }


    public static int getNextInt(int min, int max) {
        if (max < min) {
            System.err.println("Max cant be smaller than Min");
        }
        random = new Random();
        return random.nextInt(min, max);
    }

    public static Vector2[] makeSquare(int sideLength, Vector2 pos) {

        Vector2[] vertices = new Vector2[4];
        vertices[0] = new Vector2(pos.x, pos.y);
        vertices[1] = new Vector2(pos.x + sideLength, pos.y);
        vertices[2] = new Vector2(pos.x + sideLength, pos.y + sideLength);
        vertices[3] = new Vector2(pos.x, pos.y + sideLength);

        return vertices;
    }

}
