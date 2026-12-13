package LLD.Structural.adpater;

public class PaypalAdappter implements PaymentService{
    PayPalpayment paypalPayment ;

    PaypalAdappter(PayPalpayment paypalPayment){
        this.paypalPayment=paypalPayment;
    }

    @Override
    public String pay(double amount, String cusId) {
        int res=paypalPayment.pay((int)amount,Integer.parseInt(cusId));
        if(res==0){
            return "SUCESS";
        }
        return "FAILURE";
    }

}
