package es.uah.matcomp.mp.e1.ejerciciosclases.d;

/** LO COMENTAMOS PARA QUE FUNCIONEN LOS DEMÁS TESTS
class ShapeTest {
    class ShapeTest {
        void main() {
            Shape s1 = new Circle(5.5, "red", false); // Upcast Circle to Shape
            System.out.println(s1); // which version?
            System.out.println(s1.getArea()); // which version?
            System.out.println(s1.getPerimeter()); // which version?
            System.out.println(s1.getColor());
            System.out.println(s1.isFilled());
            System.out.println(s1.getRadius()); //El método getRadius solo está definido en Circle, y no en shape.
            Circle c1 = (Circle)s1; // Downcast back to Circle
            System.out.println(c1);
            System.out.println(c1.getArea());
            System.out.println(c1.getPerimeter());
            System.out.println(c1.getColor());
            System.out.println(c1.isFilled());
            System.out.println(c1.getRadius());
            Shape s2 = new Shape(); //Porque Shape es abstracto y no se puede crear un objeto de esa clase
            Shape s3 = new Rectangle(1.0, 2.0, "red", false); // Upcast
            System.out.println(s3);
            System.out.println(s3.getArea());
            System.out.println(s3.getPerimeter());
            System.out.println(s3.getColor());
            System.out.println(s3.getLength()); //Porque getLength solo está implementado en Rectangle
            Rectangle r1 = (Rectangle)s3; // downcast
            System.out.println(r1);
            System.out.println(r1.getArea());
            System.out.println(r1.getColor());
            System.out.println(r1.getLength());
            Shape s4 = new Square(6.6); // Upcast
            System.out.println(s4);
            System.out.println(s4.getArea());
            System.out.println(s4.getColor());
            System.out.println(s4.getSide()); //Porque getSide solo está implementado en la clase Square
// Take note that we downcast Shape s4 to Rectangle,
// which is a superclass of Square, instead of Square
            Rectangle r2 = (Rectangle)s4;
            System.out.println(r2);
            System.out.println(r2.getArea());
            System.out.println(r2.getColor());
            System.out.println(r2.getSide()); //Porque getSide solo está definido en Square, y r2 es de tipo Rectangle, que es la superclase de Square
            System.out.println(r2.getLength());
// Downcast Rectangle r2 to Square
            Square sq1 = (Square)r2;
            System.out.println(sq1);
            System.out.println(sq1.getArea());
            System.out.println(sq1.getColor());
            System.out.println(sq1.getSide());
            System.out.println(sq1.getLength());
        }

    }

}
 */