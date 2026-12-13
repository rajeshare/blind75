package LLD.Structural.adpater;

public class PaymentClient {
    PaymentService paymentService;

    PaymentClient(PaymentService paymentService){
        this.paymentService = paymentService;
    }

        public String makePayment(){

            String res=paymentService.pay(100,"123");

            if(res!=null&& res.equalsIgnoreCase("success")){
                return "success";
            }
            return "fail";


        }
}
