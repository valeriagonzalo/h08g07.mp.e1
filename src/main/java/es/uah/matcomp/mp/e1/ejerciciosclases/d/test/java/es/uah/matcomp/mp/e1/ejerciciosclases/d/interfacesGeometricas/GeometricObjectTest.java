package es.uah.matcomp.mp.e1.ejerciciosclases.d.interfacesGeometricas;

class GeometricObjectTest {
    void main() {
        GeometricObject g1 = new Circle(2);
        System.out.println(g1);
        System.out.println(g1.getArea());
        System.out.println(g1.getPerimeter());
        Circle c1 = (Circle)g1;
        System.out.println(c1);
        System.out.println(c1.getArea());
        System.out.println(c1.getPerimeter());

        GeometricObject g2 = new Rectangle(3,4);
        System.out.println(g2);
        System.out.println(g2.getArea());
        System.out.println(g2.getPerimeter());
        Rectangle r1 = (Rectangle)g2;
        System.out.println(r1);
        System.out.println(r1.getArea());
        System.out.println(r1.getPerimeter());
    }

}