package es.uah.matcomp.mp.e1.ejerciciosclases.d;

class AnimalTest {
        public static void main(String[] args) {

            // ===== Animal (abstract) =====

            Animal a1 = new Cat("Kitty");
            Animal a2 = new Dog("Buddy");
            Animal a3 = new BigDog("Max");

            a1.greets(); // Meow
            a2.greets(); // Woof
            a3.greets(); // Wooow


            // ===== Cat =====

            Cat c1 = new Cat("Mimi");
            System.out.println("Cat name: " + c1.name);
            c1.greets();


            // ===== Dog =====

            Dog d1 = new Dog("Rocky");
            Dog d2 = new Dog("Rex");

            System.out.println("Dog d1: " + d1.name);
            d1.greets();          // Woof
            d1.greets(d2);        // Woooooof


            // ===== BigDog =====

            BigDog bd1 = new BigDog("Thor");
            BigDog bd2 = new BigDog("Hulk");

            System.out.println("BigDog bd1: " + bd1.name);

            bd1.greets();           // Wooow (override)
            bd1.greets(d1);         // Woooooow (override Dog version)
            bd1.greets(bd2);        // Woooooooooooooooow (overload)

        }
    }
