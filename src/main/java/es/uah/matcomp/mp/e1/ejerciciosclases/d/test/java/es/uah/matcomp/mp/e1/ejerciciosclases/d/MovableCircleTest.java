package es.uah.matcomp.mp.e1.ejerciciosclases.d;

class MovableCircleTest {
    void main() {
        Movable mp1 = new MovablePoint(1,1,2,4);
        System.out.println(mp1);
        mp1.moveUp();
        System.out.println("I move up, so now I'm on " +mp1);
        mp1.moveDown();
        System.out.println("I move down, so now I'm on " + mp1);
        mp1.moveLeft();
        System.out.println("I move left, so now I'm on " + mp1);
        mp1.moveRight();
        System.out.println("I move right, so now I'm on " + mp1);

        Movable mc2 = new MovableCircle(0,0,2,4,8);
        System.out.println("I'm a regular circle now! I'm " + mc2);
        mc2.moveUp();
        System.out.println("I move up, so now I'm on " +mc2);
        mc2.moveDown();
        System.out.println("I move down, so now I'm on " + mc2);
        mc2.moveLeft();
        System.out.println("I move left, so now I'm on " + mc2);
        mc2.moveRight();
        System.out.println("I move right, so now I'm on " + mc2);
    }

}