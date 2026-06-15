package interfaceAndAbstractclass;

interface Payment{
    void pay();
}
class CreditCard implements Payment{
     public void pay(){
        System.out.println("Payment made using Creditcard");
    }
}
 class UPI implements Payment{
    public void pay(){
        System.out.println("Payment made using UPI");
    }
}
 class Debitcard implements Payment{
    public void pay(){
        System.out.println("Payment made using Debitcard");
    }
}

public class Main
{
    public static void main(String[] args) {
        Payment p1=new CreditCard();
        Payment p2=new UPI();
        Payment p3=new Debitcard();
        p1.pay();
        p2.pay();
        p3.pay();
        }
    }

