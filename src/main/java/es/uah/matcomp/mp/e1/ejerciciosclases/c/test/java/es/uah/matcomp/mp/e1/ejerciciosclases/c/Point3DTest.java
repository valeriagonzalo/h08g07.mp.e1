package es.uah.matcomp.mp.e1.ejerciciosclases.c;

class Point3DTest {
    void main() {
        // ===== Point2D =====
        // Constructor vacío
        Point2D p1 = new Point2D();
        System.out.println(p1);

        // Constructor con parámetros
        Point2D p2 = new Point2D(3.5f, 4.5f);
        System.out.println(p2);

        // Getters
        System.out.println("p2 X: " + p2.getX());
        System.out.println("p2 Y: " + p2.getY());

        // Setters individuales
        p2.setX(7.0f);
        p2.setY(8.0f);
        System.out.println("p2 after setX/setY: " + p2);

        // setXY
        p2.setXY(1.1f, 2.2f);
        System.out.println("p2 after setXY: " + p2);

        // getXY
        float[] xy = p2.getXY();
        System.out.println("p2 getXY: x=" + xy[0] + ", y=" + xy[1]);


        // ===== Point3D =====

        // Constructor vacío
        Point3D p3 = new Point3D();
        System.out.println(p3);

        // Constructor con parámetros
        Point3D p4 = new Point3D(1.0f, 2.0f, 3.0f);
        System.out.println(p4);

        // Getters
        System.out.println("p4 X: " + p4.getX());
        System.out.println("p4 Y: " + p4.getY());
        System.out.println("p4 Z: " + p4.getZ());

        // Setters individuales
        p4.setX(9.0f);
        p4.setY(8.0f);
        p4.setZ(7.0f);
        System.out.println("p4 after setters: " + p4);

        // setXYZ
        p4.setXYZ(4.4f, 5.5f, 6.6f);
        System.out.println("p4 after setXYZ: " + p4);

        // getXYZ
        float[] xyz = p4.getXYZ();
        System.out.println("p4 getXYZ: x=" + xyz[0] + ", y=" + xyz[1] + ", z=" + xyz[2]);
    }

}