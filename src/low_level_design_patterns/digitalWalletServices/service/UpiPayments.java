package low_level_design_patterns.digitalWalletServices.service;

public class UpiPayments implements PaymentStrategy{

    String upiId;

    public UpiPayments(String upiId){
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println(
                "💳 UPI: ₹" + amount
                        + " via " + upiId);
        return true;
    }
}

