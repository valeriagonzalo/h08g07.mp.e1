package es.uah.matcomp.mp.e1.ejerciciosclases.b;

class MyPointTest {
    void main() {
        // Test program to test all constructors and public methods
        MyPoint p1 = new MyPoint(); // Test constructor
        System.out.println(p1); // Test toString()
        p1.setX(8); // Test setters
        p1.setY(6);
        System.out.println("x is: " + p1.getX()); // Test getters
        System.out.println("y is: " + p1.getY());
        p1.setXY(3, 0); // Test setXY()
        System.out.println(p1.getXY()[0]); // Test getXY()
        System.out.println(p1.getXY()[1]);
        System.out.println(p1);
        MyPoint p2 = new MyPoint(0, 4); // Test another constructor
        System.out.println(p2);
        // Testing the overloaded methods distance()
        System.out.println(p1.distance(p2)); // which version?
        System.out.println("Está utilizando distance double(MyPoint another)");
        System.out.println(p2.distance(p1)); // which version? MyPoint
        System.out.println("Está utilizando distance double(MyPoint another)");
        System.out.println(p1.distance(5, 6)); // which version?
        System.out.println("Está utilizando distance double(int x, int y)");
        System.out.println(p1.distance()); // which version?
        System.out.println("Está utilizando distance double()");

        //Segunda parte

        /* Esto es para mí para saber cómo hacer un array
        int[] HOLA = {1,2,3}; //ARRAY NÚMEROS ENTEROS

        for(int i = 0; i<HOLA.length;i++) {
            System.out.println(HOLA[i]);
        }
        */

        /* Método a mano
        MyPoint p11 = new MyPoint(1,1);
        MyPoint p22 = new MyPoint(2,2);
        MyPoint[] Points = {p11,p22};
         */

        MyPoint[] Puntos = new MyPoint[10]; //Creamos un array con 10 posiciones vacías

        for(int i = 0; i<Puntos.length;i++) {
            int xCambiante = i+1;
            int yCambiante = i+1;
            Puntos[i] = new MyPoint(xCambiante,yCambiante);
        }
        //Creo los puntos (1,1) hasta (10,10)
        for (int i = 0; i<Puntos.length;i++) {
            System.out.println(); //Salto de línea
            for (int j = 0; j < Puntos.length; j++) {
                System.out.print(String.format("%.2f   ",Puntos[i].distance(Puntos[j])));
                //Formateo la distancia para que solo tenga 2 decimales
            }
        }
    }

}