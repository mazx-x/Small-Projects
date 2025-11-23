package net.mehrab.Math;

import java.awt.*;

public class Vector2 {
    public float x;
    public float y;

    public Vector2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void set(float x, float y){
        this.x = x;
        this.y = y;
    }

    public void add(Vector2 other) {
        this.x += other.x;
        this.y += other.y;
    }


    public void sub(Vector2 other) {
        this.x -= other.x;
        this.y -= other.y;
    }

    public void mult(float scaler) {
        this.x *= scaler;
        this.y *= scaler;
    }

    public float mag() {
        return (float) Math.sqrt(this.x * this.x + this.y * this.y);
    }

    public void normalize() {
        float magnitude = this.mag();
        if (magnitude != 0) {
            this.x /= magnitude;
            this.y /= magnitude;
        }
    }

    public void setMag(float mag){
        normalize();
        mult(mag);
    }

    public void limit(float max) {
        if (mag() > max) {
            setMag(max);
        }
    }

    public float heading() {
        return (float) Math.atan2(y, x);
    }

    public float dot(Vector2 v1) {
        return v1.x * this.x + this.y * v1.y;
    }

    public static Vector2 sub(Vector2 v1, Vector2 v2) {
        return new Vector2(v1.x - v2.x, v1.y - v2.y);
    }

    public static float dot(Vector2 v1, Vector2 v2) {
        return v1.x * v2.x + v1.y * v2.y;
    }

    public static double angleAB(Vector2 a, Vector2 b) {
        return Math.acos(Vector2.dot(a, b) / (a.mag() / b.mag()));
    }

    public void drawVector(Graphics2D g2d, double startX, double startY, double n, Color color) {
        g2d.setColor(color);
        g2d.drawLine(
                (int) startX,
                (int) startY,
                (int) (startX + this.x * n),
                (int) (startY + this.y * n)
        );
    }

    @Override
    public String toString() {
        return "Vector2{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
