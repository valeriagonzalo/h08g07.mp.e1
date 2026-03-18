package es.uah.matcomp.mp.e1.ejerciciosclases.a;

public class Rectangle {
    private float length = 1.0f;
    private float width =  1.0f;

    public Rectangle(float l, float w) { //rectángulo si me dan medidas
        length = l;
        width = w;
    }
    public Rectangle() { //esta si no hay medidas
    }

    public float getLength() {
        return length;
    }

    public void setLength(float NewLength) {
        length = NewLength;
    }

    public float getWidth() {
        return width;
    }

    public void setWidth(float NewWidth) {
        width = NewWidth;
    }

    public float getArea() {
        return length*width;
    }

    public float getPerimeter() {
        return 2*length+2*width;
    }

    public String toString() {
        return "Rectangle[length=" + length + ",width=" + width + "]";
    }
}
