package es.uah.matcomp.mp.e1.ejerciciosclases.b;

public class MyTriangle {
    private MyPointTriangle v1;
    private MyPointTriangle v2;
    private MyPointTriangle v3;
    public MyTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
        v1 = new MyPointTriangle(x1,y1);
        v2 = new MyPointTriangle(x2,y2);
        v3 = new MyPointTriangle(x3,y3);
    }

    public MyTriangle(MyPointTriangle v1, MyPointTriangle v2, MyPointTriangle v3) {
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
    }

    public String toString() {
        return "MyTriangle[v1=("+v1.getX()+","+v1.getY()+"),v2="+v2.getX()+","+v2.getY()+"),v3="+v3.getX()+","+v3.getY()+")]";
    }

    public double getPerimeter() {
        return v1.distance(v2)+v2.distance(v3)+v3.distance(v1);
    }

    public String getType(){
        double dist12 = Math.round((v1.distance(v2))*100)/100;
        double dist23 = Math.round((v2.distance(v3))*100)/100;
        double dist31 = Math.round((v3.distance(v1))*100)/100;
        String type = "";
        if(dist12 == dist23 && dist23 == dist31) { // && significa AND
            type = "Equilateral";
        }
        else {
            if (dist12 == dist23 || dist12 == dist31 || dist23 == dist31) { // || significa or
                type = "Isosceles";
            }
            else {
                type = "Scalene";
            }
        }
        return type;
    }
}
