package es.uah.matcomp.mp.e1.ejerciciosclases.c;

public class Cylinder extends Circle{ //Cylinder utilizado en 3.1
    private double height;

    public Cylinder() { //Constructor con color, radio y altura por defecto
        super(); // LLama a la superclase
        height = 1.0;
    }

    public Cylinder(double height) { //Radio y color por defecto pero altura dada
        super();
        this.height = height;
    }

    public Cylinder(double radius, double height) { //Color por defecto pero radio y altura dados
        super(radius);
        this.height = height;
    }

    public Cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public double getArea() {
        return 2*Math.PI*height + 2*super.getArea();
    }

    public double getVolume() {
        return super.getArea()*height;
    }

    @Override //Anotación
    public String toString() {
        return "Cylinder: subclass of "+ super.toString() + "height=" + height;
    }

}
