package es.uah.matcomp.mp.e1.ejerciciosclases.b;

class MyCircleTest {
    void main() {
        MyCircle c1 = new MyCircle();
        MyCircle c2 = new MyCircle(1,1,2);
        MyPoint p1 = new MyPoint(-1,-1);
        MyCircle c3 = new MyCircle(p1,3);
        System.out.println("El primer círculo es "+c1);
        System.out.println("El segundo círculo es "+c2);
        System.out.println("El tercer círculo es "+c3);
        c1.setRadius(2);
        System.out.println("Ahora el primer radio es "+ c1.getRadius());
        MyPoint p2 = new MyPoint(3,3);
        c1.setCenter(p2);
        System.out.println("Ahora el primer centro es "+c1.getCenter());
        c1.setCenterX(0);
        System.out.println("Ahora la coordenada X del primer centro es "+c1.getCenterX());
        c1.setCenterY(0);
        System.out.println("Ahora la coordenada Y del primer centro es "+c1.getCenterY());
        c1.setCenterXY(-9,-9);
        int [] c1Center = c1.getCenterXY();
        String str1Center = "("+c1Center[0]+","+c1Center[1]+")";
        System.out.println("Ahora las coordenadas (x,y) del primer centro son "+str1Center);
        System.out.println("El área del primer círculo es "+c1.getArea());
        System.out.println("La circumferencia del primer círculo es "+c1.getCircumference());
        System.out.println("La distancia entre "+c2+ " y "+c3+" es "+c2.distance(c3));
    }

}