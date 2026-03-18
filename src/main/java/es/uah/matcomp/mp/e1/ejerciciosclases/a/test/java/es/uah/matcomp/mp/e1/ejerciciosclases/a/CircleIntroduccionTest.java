package es.uah.matcomp.mp.e1.ejerciciosclases.a;

class CircleIntroduccionTest {
    public static void main(String[] args) {
// Declare an instance of Circle class called c1.
// Construct the instance c1 by invoking the "default" constructor
// which sets its radius and color to their default value.
        CircleIntroduccion c1 = new CircleIntroduccion();
// Invoke public methods on instance c1, via dot operator.
        System.out.println("The circle has radius of "
                + c1.getRadius() + " and area of " + c1.getArea());
//The circle has radius of 1.0 and area of 3.141592653589793
// Declare an instance of class circle called c2.
// Construct the instance c2 by invoking the second constructor
// with the given radius and default color.
        CircleIntroduccion c2 = new CircleIntroduccion(2.0);
// Invoke public methods on instance c2, via dot operator.
        System.out.println("The circle has radius of "
                + c2.getRadius() + " and area of " + c2.getArea());
//The circle has radius of 2.0 and area of 12.566370614359172

        CircleIntroduccion c4 = new CircleIntroduccion(); // construct an instance of Circle
        c4.setRadius(5.5); // change radius
        System.out.println("radius is: " + c4.getRadius()); // Print radius via getter
        c4.setColor("green"); // Change color
        System.out.println("color is: " + c4.getColor()); // Print color via getter
// You cannot do the following because setRadius() returns void, which cannot be printed
        //System.out.println(c4.setRadius(4.4)); Lo anoto para poder ejecutar el programa

        CircleIntroduccion c5 = new CircleIntroduccion(5.5);
        System.out.println(c5.toString()); // explicit call

        CircleIntroduccion c6 = new CircleIntroduccion(6.6);
        System.out.println(c6.toString()); // explicit call
        System.out.println(c6); // println() calls toString() implicitly, same as above
        System.out.println("Operator '+' invokes toString() too: " + c6); // '+' invokes toString() too
    }

}