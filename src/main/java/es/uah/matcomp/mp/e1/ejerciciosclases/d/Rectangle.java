package es.uah.matcomp.mp.e1.ejerciciosclases.d;

public class Rectangle extends Shape {
    protected double width = 1.0;
    protected double length = 1.0;

    public Rectangle() {

    }

    public Rectangle(double width, double lenght, String color, boolean filled) {
        super(color,filled);
        this.width = width;
        this.length = lenght;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    @Override
    public double getArea() {
        return width * length;
    }

    @Override
    public double getPerimeter() {
        return 2*width + 2* length;
    }

    @Override
    public String toString() {
        return "Rectangle["+super.toString()+",width="+width+",length="+ length +"]";
    }
}
