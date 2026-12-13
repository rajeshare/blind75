package LLD.Structural.adpater;


public class RazorPayAdapter implements PaymentService{
    RazorPay razorPay;

    RazorPayAdapter(RazorPay razorPay){
        this.razorPay=razorPay;
    }

    @Override
    public String pay(double amount, String cusId) {
        boolean res=razorPay.payService((int)amount,cusId);
        if(res){
            return "SUCESS";
        }
        return "FAILURE";
    }

}
