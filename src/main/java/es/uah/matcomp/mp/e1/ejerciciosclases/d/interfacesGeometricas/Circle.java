package es.uah.matcomp.mp.e1.ejerciciosclases.d.interfacesGeometricas;

public class Circle implements GeometricObject { //Este es el círculo utlizado para 6.2
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI*Math.pow(radius,2);
    }


    public double getPerimeter() {
        return 2*Math.PI*radius;
    }

    @Override
    public String toString() {
        return "Circle[radius="+radius+"]";
    }
}
