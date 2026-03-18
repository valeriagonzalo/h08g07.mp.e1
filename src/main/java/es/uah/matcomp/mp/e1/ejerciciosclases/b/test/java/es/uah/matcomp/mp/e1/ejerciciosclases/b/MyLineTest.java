package es.uah.matcomp.mp.e1.ejerciciosclases.b;

class MyLineTest {
    void main() {
        MyLine l1 = new MyLine(1,1,2,2); //Line with coords
        MyPoint p1 = new MyPoint(3,3);
        MyPoint p2 = new MyPoint(4,4);
        MyLine l2 = new MyLine(p1,p2); //Line with points
        System.out.println("My first line is "+l1);
        System.out.println("My second line is " +l2);
        System.out.println("My first line begins in "+l1.getBegin());
        System.out.println("My fist line ends in "+l1.getEnd());
        l1.setBegin(p1);
        l1.setEnd(p2);
        System.out.println("My first line is now "+l1);
        System.out.println("My first line begins in x="+l1.getBeginX());
        System.out.println("My first line begins  in y="+l1.getBeginY());
        System.out.println("My first line ends in x="+l1.getEndX());
        System.out.println("My first line ends in y="+l1.getEndY());
        l1.setBeginX(1);
        l1.setBeginY(1);
        l1.setEndX(2);
        l1.setEndY(2);
        int[] l1Begin = l1.getBeginXY();
        String str1Begin = "("+l1Begin[0]+","+l1Begin[1]+")";
        int[] l1End = l1.getEndXY();
        String str1End = "("+l1End[0]+","+l1End[1]+")";
        System.out.println("My first line starts in "+str1Begin); //Array
        System.out.println("My first line ends in "+str1End); //Array
        l1.setBeginXY(5,5);
        l1.setEndXY(6,6);
        System.out.println("My first line is now "+l1);
        System.out.println("My first line's length is "+l1.getLenght());
        System.out.println("My first line's gradient is "+ l1.getGradient());


    }

}