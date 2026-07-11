package org.firstinspires.ftc.teamcode.Subsystems;

public class Vector2D {
    private double i;
    private double j;
    public Vector2D(double i, double j) {
        this.i = i;
        this.j = j;
    }

    public Vector2D(double radians, double magnitude, boolean isPolar) {
        if (isPolar) {
            this.i = magnitude * Math.cos(radians);
            this.j = magnitude * Math.sin(radians);
        }
        if (!isPolar) {
            this.i = i;
            this.j = j;
        }
    }

    public double getI() {
        return this.i;
    }

    public double getJ() {
        return this.j;
    }

    public double getMagnitude() {
        return Math.sqrt(Math.pow(this.i, 2) + Math.pow(this.j, 2));
    }

    public double getAngle() {
        return Math.atan(this.j / this.i);
    }

    public Vector2D unit() {
        double magnitude = getMagnitude();
        double newI = this.i / magnitude;
        double newJ = this.j / magnitude;
        return new Vector2D(newI, newJ);
    }

    public Vector2D addVector(Vector2D vector2) {
        double newI = this.i + vector2.i;
        double newJ = this.j + vector2.j;
        return new Vector2D(newI, newJ);
    }
    public Vector2D subtractVector(Vector2D vector2) {
        double newI = this.i - vector2.i;
        double newJ = this.j - vector2.j;
        return new Vector2D(newI, newJ);
    }

    public double dotProduct(Vector2D vector2) {
        return this.i * vector2.getI() + this.j * vector2.getJ();
    }

    public double angleBetweenVectors(Vector2D vector2) {
        return Math.atan(dotProduct(vector2) / (this.getMagnitude() * vector2.getMagnitude()));
    }

    public Vector2D rotateVector(double radians) {
        double newI = this.i * Math.cos(Math.toDegrees(radians)) - this.j * Math.sin(Math.toDegrees(radians)); // according to the internet
        double newJ = this.i * Math.sin(Math.toDegrees(radians)) + this.j * Math.cos(Math.toDegrees(radians));
        return new Vector2D(newI, newJ);
    }
}
