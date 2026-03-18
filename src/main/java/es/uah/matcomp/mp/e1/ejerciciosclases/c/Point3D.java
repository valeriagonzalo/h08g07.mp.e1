package es.uah.matcomp.mp.e1.ejerciciosclases.c;

public class Point3D extends Point2D{
    float z = 0.0f;
    public Point3D(float x, float y, float z) {
        super(x, y);
        this.z = z;
    }

    public Point3D() {
        super();
        this.z = 0.0f;
    }

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }

    public void setXYZ(float x, float y, float z) {
        super.setXY(x,y);
        this.z = z;
    }

    public float[] getXYZ() { //No sé hacerlo con getXY
        return new float[]{super.getX(), super.getY(), z};
    }

    @Override
    public String toString() {
        return "("+super.getX()+","+super.getY()+","+z+")";
    }
}
