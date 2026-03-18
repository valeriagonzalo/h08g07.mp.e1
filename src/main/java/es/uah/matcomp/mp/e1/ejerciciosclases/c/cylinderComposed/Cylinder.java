package es.uah.matcomp.mp.e1.ejerciciosclases.c.cylinderComposed;

public class Cylinder extends Circle { // Es una subclase derivada de Circle
    private Circle base;
    private double height;

    public Cylinder() { //Constructor con color, radio y altura por defecto
        base = new Circle(); // LLama a la superclase
        height = 1.0;
    }

    public Cylinder(double height) { //Radio y color por defecto pero altura dada
        base = new Circle();
        this.height = height;
    }
//FALTA POR CAMBIAR A PARTIR DE AQUÍ
    public Cylinder(double radius, double height) { //Color por defecto pero radio y altura dados
        super(radius);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public double getArea() { //Revisar este y el otro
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
