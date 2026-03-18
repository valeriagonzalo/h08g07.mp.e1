package es.uah.matcomp.mp.e1.ejerciciosclases.c;

class MovablePointTest {
    void main() {

        // ===== Point =====
        // Constructor vacío
        Point p1 = new Point();
        System.out.println(p1);

        // Constructor con parámetros
        Point p2 = new Point(2.5f, 3.5f);
        System.out.println(p2);

        // Getters
        System.out.println("p2 X: " + p2.getX());
        System.out.println("p2 Y: " + p2.getY());

        // Setters
        p2.setX(5.0f);
        p2.setY(6.0f);
        System.out.println("p2 after setters: " + p2.toString());

        // setXY
        p2.setXY(1.1f, 2.2f);
        System.out.println("p2 after setXY: " + p2.toString());

        // getXYZ (aunque realmente devuelve XY 👀)
        float[] coords = p2.getXYZ();
        System.out.println("p2 getXYZ: x=" + coords[0] + ", y=" + coords[1]);


        // ===== MovablePoint =====

        // Constructor vacío
        MovablePoint mp1 = new MovablePoint();
        System.out.println(mp1);

        // Constructor con parámetros
        MovablePoint mp2 = new MovablePoint(1.0f, 2.0f, 0.5f, 1.5f);
        System.out.println(mp2);

        // Getters
        System.out.println("mp2 X: " + mp2.getX());
        System.out.println("mp2 Y: " + mp2.getY());
        System.out.println("mp2 XSpeed: " + mp2.getXSpeed());
        System.out.println("mp2 YSpeed: " + mp2.getYSpeed());

        // Setters
        mp2.setX(10.0f);
        mp2.setY(20.0f);
        mp2.setXSpeed(2.0f);
        mp2.setYSpeed(3.0f);
        System.out.println("mp2 after setters: " + mp2.toString());

        // setSpeed
        mp2.setSpeed(1.1f, 2.2f);
        System.out.println("mp2 after setSpeed: " + mp2.toString());

        // getSpeed
        float[] speed = mp2.getSpeed();
        System.out.println("mp2 getSpeed: xSpeed=" + speed[0] + ", ySpeed=" + speed[1]);

        // move()
        mp2.move();
        System.out.println("mp2 after move(): " + mp2.toString());
    }
}