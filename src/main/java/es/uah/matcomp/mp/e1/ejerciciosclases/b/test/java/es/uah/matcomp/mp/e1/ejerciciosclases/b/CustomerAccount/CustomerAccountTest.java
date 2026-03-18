package es.uah.matcomp.mp.e1.ejerciciosclases.b.CustomerAccount;

class CustomerAccountTest {
    public static void main(String[] args) {
// Test Customer class
        es.uah.matcomp.mp.e1.ejerciciosclases.b.CustomerAccount.Customer c1 = new es.uah.matcomp.mp.e1.ejerciciosclases.b.CustomerAccount.Customer(707,"Romina Pariente",'f');
        System.out.println(c1); // Customer's toString()
        System.out.println("id is: " + c1.getId());
        System.out.println("name is: " + c1.getName());
        System.out.println("gender is: " + c1.getGender());
        es.uah.matcomp.mp.e1.ejerciciosclases.b.CustomerAccount.Customer c2 = new es.uah.matcomp.mp.e1.ejerciciosclases.b.CustomerAccount.Customer(202,"Mario casas",'m');
// Test Account class
        Account acc1 = new Account(30,c1, 7000.1234);
        Account acc2 = new Account (70,c2);
        System.out.println(acc1);
        System.out.println(acc2);
        acc2.setBalance(300);
        System.out.println(acc2);
        System.out.println("account id is: " + acc1.getId());
        System.out.println("customer is: " + acc1.getCustomer()); // Customer's toString()
        System.out.println("balance is: " + acc1.getBalance());
        System.out.println("customer name is: " + acc1.getCustomerName());
        acc2.deposit(20);
        System.out.println(acc2);
        acc1.withdraw(10);
        System.out.println(acc1);
        acc2.withdraw(400);
        System.out.println(acc2);
    }

}