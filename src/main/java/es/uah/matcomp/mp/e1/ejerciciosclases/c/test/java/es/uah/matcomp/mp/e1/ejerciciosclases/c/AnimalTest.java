package es.uah.matcomp.mp.e1.ejerciciosclases.c;

class AnimalTest {
    public static void main(String[] args) {

        // ===== Animal =====

        Animal a1 = new Animal();
        System.out.println(a1);

        Animal a2 = new Animal("Generic Animal");
        System.out.println(a2);


        // ===== Mammal =====

        Mammal m1 = new Mammal();
        System.out.println(m1);

        Mammal m2 = new Mammal("Mammal Name");
        System.out.println(m2);


        // ===== Cat =====

        Cat c1 = new Cat("Kitty");
        System.out.println(c1);

        // Method
        c1.greets();


        // ===== Dog =====

        Dog d1 = new Dog("Buddy");
        Dog d2 = new Dog("Rocky");

        System.out.println(d1);
        System.out.println(d2);

        // Methods
        d1.greets();          // normal greet
        d1.greets(d2);        // overloaded greet

    }
}
//NO puedo llamar a greets() de un animal porque el método no está definido dentro de esa clase
