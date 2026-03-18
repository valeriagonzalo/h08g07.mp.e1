package es.uah.matcomp.mp.e1.ejerciciosclases.d.interfacesGeometricas;

class Circle2Test {
    void main() {
        Circle2 c1 = new Circle2();
        Circle2 c2 = new Circle2(8);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("The area of the first circle is " +c1.getArea());
        System.out.println("The perimeter of the first circle is " +c1.getArea());

        //Let's test ResizableCircle now

        ResizableCircle rc1 = new ResizableCircle(4);
        System.out.println(rc1);
        rc1.resize(70);
        System.out.println("Our resized circle is now " + rc1);
    }

}