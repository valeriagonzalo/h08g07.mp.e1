package es.uah.matcomp.mp.e1.ejerciciosclases.c.shapeSubclasses;

class ShapeTest {
    void main() {
        // ===== Shape =====

        Shape s1 = new Shape();
        System.out.println(s1);

        Shape s2 = new Shape("blue", false);
        System.out.println(s2);

        // Getters & Setters
        s2.setColor("green");
        s2.setFilled(true);
        System.out.println("s2 after setters: color=" + s2.getColor()
                + ", filled=" + s2.isFilled());


        // ===== Circle =====

        Circle c1 = new Circle();
        System.out.println(c1);

        Circle c2 = new Circle(2.5);
        System.out.println(c2);

        Circle c3 = new Circle(3.0, "yellow", false);
        System.out.println(c3);

        // Getters + methods
        System.out.println("c3 radius: " + c3.getRadius());
        System.out.println("c3 area: " + c3.getArea());
        System.out.println("c3 perimeter: " + c3.getPerimeter());

        // Setter
        c3.setRadius(5.0);
        System.out.println("c3 after setRadius: " + c3);


        // ===== Rectangle =====

        Rectangle r1 = new Rectangle();
        System.out.println(r1);

        Rectangle r2 = new Rectangle(4.0, 5.0, "pink", true);
        System.out.println(r2);

        // Getters + methods
        System.out.println("r2 width: " + r2.getWidth());
        System.out.println("r2 length: " + r2.getLength());
        System.out.println("r2 area: " + r2.getArea());
        System.out.println("r2 perimeter: " + r2.getPerimeter());

        // Setters
        r2.setWidth(6.0);
        r2.setLength(7.0);
        System.out.println("r2 after setters: " + r2);


        // ===== Square =====

        Square sq1 = new Square();
        System.out.println(sq1);

        Square sq2 = new Square(4.0);
        System.out.println(sq2);

        Square sq3 = new Square(5.0, "black", false);
        System.out.println(sq3);

        // Getters + methods
        System.out.println("sq3 side: " + sq3.getSide());
        System.out.println("sq3 area: " + sq3.getArea());
        System.out.println("sq3 perimeter: " + sq3.getPerimeter());

        // Setters
        sq3.setSide(10.0);
        System.out.println("sq3 after setSide: " + sq3);

        // Testing overridden setWidth/setHeight
        sq3.setWidth(8.0);
        sq3.setLength(6.0);
        System.out.println("sq3 after setWidth/setHeight: " + sq3);
    }
}