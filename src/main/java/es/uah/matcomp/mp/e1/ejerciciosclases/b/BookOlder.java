package es.uah.matcomp.mp.e1.ejerciciosclases.b;

public class BookOlder { //Clase de 2.1
    private String name;
    private AuthorOld authorOld;
    private double price;
    private int qty = 0;
    public BookOlder(String name, AuthorOld authorOld, double price){
        this.name = name;
        this.authorOld = authorOld;
        this.price = price;
    }

    public BookOlder(String name, AuthorOld authorOld, double price, int qty){
        this.name = name;
        this.authorOld = authorOld;
        this.price = price;
        this.qty = qty;
    }

    public String getName() {
        return name;
    }

    public AuthorOld getAuthor() {
        return authorOld;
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
        return "Book[name="+name+","+ authorOld +",price="+price+",qty="+qty+"]";
        //con poner authorOld te hace el toString de la clase AuthorOld
    }

    //Nuevos métodos

    public String getAuthorName(){
        return authorOld.getName();
    }

    public String getAuthorEmail(){
        return authorOld.getEmail();
    }

    public char getAuthorGender(){
        return authorOld.getGender();
    }
}
