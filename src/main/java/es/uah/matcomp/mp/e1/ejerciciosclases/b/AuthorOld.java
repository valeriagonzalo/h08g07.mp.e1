package es.uah.matcomp.mp.e1.ejerciciosclases.b;

public class AuthorOld { //Author utilizado en 2.1
    private String name;
    private String email;
    private char gender;
    public AuthorOld(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        if (gender != 'm' && gender != 'f') { //como el género solo puede ser o 'm' o 'f', si no lo cumple, lo cambiamos para que lo haga
            gender = 'f';
        }
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public char getGender(){
        return gender;
    }

    public String toString(){
        return "Author[name="+name+",email="+email+",gender="+gender+"]";
    }
}
