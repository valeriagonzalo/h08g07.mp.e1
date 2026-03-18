package es.uah.matcomp.mp.e1.ejerciciosclases.b;

class MyTriangleTest {
    void main() {
        MyTriangle t1 = new MyTriangle(0,0,1,1,1,-1); //Triángulo isósceles
        MyPointTriangle v1 = new MyPointTriangle(0,0);
        MyPointTriangle v2 = new MyPointTriangle(2,0);
        MyPointTriangle v3 = new MyPointTriangle(1,Math.sqrt(3));
        MyTriangle t2 = new MyTriangle(v1,v2,v3); //Triángulo equilátero
        MyTriangle t3 = new MyTriangle(0,0,1,1,-7,2); //Escaleno
        System.out.println(t1);
        System.out.println("El perímetro del primer triángulo es "+t1.getPerimeter());
        System.out.println(t1 + " is "+ t1.getType());
        System.out.println(t2 + " is "+ t2.getType());
        System.out.println(t3 + " is "+ t3.getType());
    }

}