package es.uah.matcomp.mp.e1.ejerciciosclases.c;

public class Person {
    private String name;
    private String adress;
    public Person(String name, String adress) {
        this.name = name;
        this.adress = adress;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return adress;
    }

    public void setAddress(String adress) {
        this.adress = adress;
    }

    @Override
    public String toString() {
        return "Person[name=" + name + ", adress=" + adress + "]";
    }
}
