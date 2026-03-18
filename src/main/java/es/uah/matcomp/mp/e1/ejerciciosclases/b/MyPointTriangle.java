package es.uah.matcomp.mp.e1.ejerciciosclases.b;

public class MyPointTriangle { /*
 hemos creado una nueva clase MyPoint específica para MyTriangle
 para que no diese errores a la hora de usar puntos no enteros
 en el main para poder comprobar bien los tres tipos de triángulos */
    private double x = 0;
    private double y = 0;

    public MyPointTriangle() {
        x = 0;
        y = 0;
    }

    public MyPointTriangle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x){
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y){
        this.y = y;
    }

    public double[] getXY() {
        return new double[]{x,y};
    }

    public void setXY(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public String toString() {
        return "("+x+","+y+")";
    }

    public double distance(double x2, double y2) {
        return  Math.sqrt(Math.pow(x2-x,2)+Math.pow(y2-y,2));
    }

    public double distance(MyPointTriangle another) {
        return Math.sqrt(Math.pow(another.x-x,2)+Math.pow(another.y-y,2));
    }

    public double distance() {
        return  Math.sqrt(Math.pow(0-x,2)+Math.pow(0-y,2));
    }
}
