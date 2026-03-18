package es.uah.matcomp.mp.e1.ejerciciosclases.d.interfacesGeometricas;

public class Circle2 implements GeometricObject { //este es el círculo utilizado para 6.5
    protected double radius;

    public Circle2() {
        radius = 1;
    }
    public Circle2(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI*Math.pow(radius,2);
    }

    @Override
    public double getPerimeter() {
        return 2*Math.PI*radius;
    }

    @Override
    public String toString() {
        return "Circle2[radius="+radius+"]";
    }
}
