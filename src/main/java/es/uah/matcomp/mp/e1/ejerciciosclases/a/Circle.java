package es.uah.matcomp.mp.e1.ejerciciosclases.a;

public class Circle {

    private double radius = 1.0; //digo q un círculo tiene q tener radio

    //ahora defino todas las cosas q puede hacer un circulo

    public Circle() { //esto es para cuando NO me dan el radio
    }

    public Circle(double r) { //esto es para cuando me dan el radio
        radius = r;
    }


    public double getRadius() { //cojo el radio y lo devuelvo
        return radius;
    }

    public void setRadius(double RadiusDado) { //digo q le meto un número q es el RadiousDado
        radius = RadiusDado;
    }

    public double getArea() {
        return radius*radius*Math.PI; //radio^2*pi, y lo devuelvo
    }

    public double getCircumference() {
        return 2*radius*Math.PI; //devueldo la circunferencia 2*PI*radio
    }


    public String toString() {
        return "Circle[radius=" + radius + "]";
    }
}
