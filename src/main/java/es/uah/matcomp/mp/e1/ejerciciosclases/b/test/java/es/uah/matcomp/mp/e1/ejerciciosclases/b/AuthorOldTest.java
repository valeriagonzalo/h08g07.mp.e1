package es.uah.matcomp.mp.e1.ejerciciosclases.b;

class AuthorOldTest { //Test para Author de 2.1
    void main() {
        AuthorOld ahTeck = new AuthorOld("Tan Ah Teck", "ahteck@nowhere.com", 'm');
        System.out.println(ahTeck);
        ahTeck.setEmail("paulTan@nowhere.com");
        System.out.println("name is: " + ahTeck.getName());
        System.out.println("email is: " + ahTeck.getEmail());
        System.out.println("gender is: " + ahTeck.getGender());
    }
}