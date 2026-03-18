package es.uah.matcomp.mp.e1.ejerciciosclases.b;

public class BookOld { //Book en 2.2 (no reescribimos el BookOlder para tener ambos y ver que ambos funcionan)
    private String name;
    private AuthorOld[] authorsOld;
    private double price;
    private int qty = 0;
    public BookOld(String name, AuthorOld[] authorsOld, double price){
        this.name = name;
        this.authorsOld = authorsOld;
        this.price = price;
    }

    public BookOld(String name, AuthorOld[] authorsOld, double price, int qty){
        this.name = name;
        this.authorsOld = authorsOld;
        this.price = price;
        this.qty = qty;
    }

    public String getName() {
        return name;
    }

    public AuthorOld[] getAuthors() {
        return authorsOld;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String toString() {
        String allAuthorInfo = "";
        for  (AuthorOld authorOld : authorsOld) { //por cada autor dentro del array AuthorOld
            allAuthorInfo += authorOld.toString();
        }
        return "Book[name="+name+",authors={"+allAuthorInfo+"},price="+price+",qty="+qty+"]";
        //con poner author te hace el toString de la clase Author
    }

    public String getAuthorName() {
        String allAuthorNames = "";
        for (AuthorOld a : authorsOld) { //Me va a repetir con cada autor del array Author
            allAuthorNames += a.getName() + ","; //Coge el nombre de cada autor y lo mete al String
        }
        return allAuthorNames;
    }
}
