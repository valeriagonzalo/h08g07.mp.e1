package es.uah.matcomp.mp.e1.ejerciciosclases.b;

public class MyLine {
    MyPoint begin;
    MyPoint end;
    public MyLine(int x1, int y1, int x2, int y2) {
        begin = new MyPoint(x1,y1);
        end = new MyPoint(x2,y2);
    }

    public MyLine(MyPoint begin, MyPoint end) {
        this.begin = begin;
        this.end = end;
    }

    public MyPoint getBegin() {
        return begin;
    }

    public void setBegin(MyPoint begin) {
        this.begin = begin;
    }

    public MyPoint getEnd() {
        return end;
    }

    public void setEnd(MyPoint end) {
        this.end = end;
    }

    public int getBeginX() {
        return begin.getX();
    }

    public void setBeginX(int beginX) {
        this.begin.setX(beginX);
    }

    public int getBeginY() {
        return begin.getY();
    }

    public void setBeginY(int beginY) {
        this.begin.setY(beginY);
    }

    public int getEndX() {
        return end.getX();
    }

    public void setEndX(int endX) {
        this.end.setX(endX);
    }

    public int getEndY() {
        return end.getY();
    }

    public void setEndY(int endY) {
        this.end.setY(endY);
    }

    public int[] getBeginXY() {
        return begin.getXY();
    }

    public void setBeginXY(int x, int y) {
        begin.setX(x);
        begin.setY(y);
    }

    public int[] getEndXY() {
        return end.getXY();
    }

    public void setEndXY(int x, int y) {
        end.setX(x);
        end.setY(y);
    }

    public double getLenght() {
        return begin.distance(end); // distancia de MyPoint con el begin y el end
    }

    public double getGradient() {
        int xDiff =  end.getX() - begin.getX();
        int yDiff = end.getY() - begin.getY();
        return Math.atan2(yDiff, xDiff); //No sé muy bien los procesos matemáticos
    }

    public String toString() {
        return "MyLine[begin=("+begin.getX()+","+begin.getY()+"),end=("+end.getX()+","+end.getY()+")]";
    }
}
