package es.uah.matcomp.mp.e1.ejerciciosclases.b;

class BookOldTest { //Test de Book de 2.2 (BookOld)
    void main() {
        AuthorOld[] authors = new AuthorOld[2];

        authors[0] = new AuthorOld("Tan Ah Teck", "AhTeck@somewhere.com",'m');

        authors[1] = new AuthorOld("Paul Tan", "Paul@nowhere.com", 'm');

        BookOld javaDummy = new BookOld("Java for Dummy", authors, 19.99,99);
        System.out.println(javaDummy);
    }

}