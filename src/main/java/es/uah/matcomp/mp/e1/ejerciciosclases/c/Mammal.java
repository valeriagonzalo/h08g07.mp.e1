package es.uah.matcomp.mp.e1.ejerciciosclases.c;

public class Mammal extends Animal {

    public Mammal() {
        super();
    }

    public Mammal(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Mammal["+super.toString()+"]";
    }
}
