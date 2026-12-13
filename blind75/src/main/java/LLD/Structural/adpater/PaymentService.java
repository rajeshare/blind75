package LLD.Structural.adpater;

public interface PaymentService {

    public String pay(double amount,String cusId);


}
/*public class PaymentService {
    /*PayPalpayment paypalPayment=new PayPalpayment();

    public String pay(int amount,int cusId){
        int resu=paypalPayment.pay(amount,cusId);

        if(resu==1){
            return "Payment Success";
        }
        return "Fali";
    }

    }*/



