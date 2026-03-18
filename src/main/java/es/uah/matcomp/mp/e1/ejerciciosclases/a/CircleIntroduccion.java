package es.uah.matcomp.mp.e1.ejerciciosclases.a;

public class CircleIntroduccion {
    private double radius = 1.0;
    private String color = "red";

    public CircleIntroduccion() {

    }

    public CircleIntroduccion(double radius) {
        this.radius = radius;
    }

    public CircleIntroduccion(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String toString() {
        return "CircleIntroduccion[radius=" + radius + ", color=" + color + "]";
    }

    public double getArea() {
        return Math.PI*Math.pow(radius,2);
    }
}

