package low_level_design_patterns.digitalWalletServices.observer;

import low_level_design_patterns.digitalWalletServices.service.Transaction;

public class EmailObserver implements WalletObserver{
    private String email;

    public EmailObserver(String email){
        this.email = email;
    }

    @Override
    public void onTransaction(Transaction txn) {
        System.out.println(
                "📧 Email → " + email
                        + ": " + txn.getDescription()
                        + " | ₹" + txn.getAmount());
    }
}
