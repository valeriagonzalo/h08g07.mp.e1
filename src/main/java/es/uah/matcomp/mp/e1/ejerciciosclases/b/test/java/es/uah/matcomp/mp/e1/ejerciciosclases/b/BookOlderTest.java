package es.uah.matcomp.mp.e1.ejerciciosclases.b;

class BookOlderTest { //Test para Book de 2.1
    void main () {
        // Construct an author instance
        AuthorOld ahTeck = new AuthorOld("Tan Ah Teck", "ahteck@nowhere.com", 'm');
        System.out.println(ahTeck); // Author's toString()
        BookOlder dummyBook = new BookOlder("Java for dummy", ahTeck, 19.95, 99); // Test Book's Constructor
        System.out.println(dummyBook); // Test Book's toString()
// Test Getters and Setters
        dummyBook.setPrice(29.95);
        dummyBook.setQty(28);
        System.out.println("name is: " + dummyBook.getName());
        System.out.println("price is: " + dummyBook.getPrice());
        System.out.println("qty is: " + dummyBook.getQty());
        System.out.println("Author is: " + dummyBook.getAuthor()); // Author's toString()
        System.out.println("Author's name is: " + dummyBook.getAuthor().getName());
        System.out.println("Author's email is: " + dummyBook.getAuthor().getEmail());
// Use an anonymous instance of Author to construct a Book instance
        BookOlder anotherBook = new BookOlder("more Java",
                new AuthorOld("Paul Tan", "paul@somewhere.com", 'm'), 29.95);
        System.out.println(anotherBook); // toString()

        System.out.println("Author's name is: " + dummyBook.getAuthorName());
        System.out.println("Author's email is: " + dummyBook.getAuthorEmail());
        System.out.println("Author's gender is: "+ dummyBook.getAuthorGender());
    }

}