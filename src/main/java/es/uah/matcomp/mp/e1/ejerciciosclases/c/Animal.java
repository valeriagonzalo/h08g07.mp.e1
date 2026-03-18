package es.uah.matcomp.mp.e1.ejerciciosclases.c;

public class Animal {
    public String name;

    public Animal() {
        name = "";
    }

    public Animal(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Animal[name="+name+"]";
    }
}
