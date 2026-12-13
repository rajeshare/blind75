package LLD.Structural.adpater;

public class Main {

    public static void main(String[] args) {

        new PaymentClient(new PaypalAdappter(new PayPalpayment())).makePayment();
    }
}
