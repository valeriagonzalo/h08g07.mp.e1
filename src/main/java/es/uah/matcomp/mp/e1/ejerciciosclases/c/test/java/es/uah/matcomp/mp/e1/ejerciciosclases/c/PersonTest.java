package es.uah.matcomp.mp.e1.ejerciciosclases.c;

class PersonTest {
    public void main() {
        Person p1 = new Person("Juan","C/ Octavio Paz, 18");
        System.out.println(p1);
        System.out.println("name is " + p1.getName());
        p1.setAddress("Av. de España, 23");
        System.out.println("address is now " + p1.getAddress());

        Student s1 = new Student("Mari", "C/ Octavio Paz, 11", "Psychology", 3, 234.2);
        System.out.println(s1);
        System.out.println("name is " + s1.getName());
        System.out.println("address is " + s1.getAddress());
        s1.setProgram("Technology");
        System.out.println("program is now " + s1.getProgram());
        s1.setYear(2);
        System.out.println("year is now " + s1.getYear());
        s1.setFee(111.2);
        System.out.println("fee is now " + s1.getFee());

        Staff st1 = new Staff("Juanjo", "C/ Federico García Lorca,3", "GSD Alcalá", 30.0);
        System.out.println(st1);
        System.out.println("name is " + st1.getName());
        System.out.println("address is " + st1.getAddress());
        st1.setSchool("GSD Vallecas");
        System.out.println("school is now " + st1.getSchool());
        st1.setPay(40.2);
        System.out.println("pay is now " + st1.getPay());

    }

}