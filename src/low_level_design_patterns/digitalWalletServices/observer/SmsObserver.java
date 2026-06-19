package low_level_design_patterns.digitalWalletServices.observer;

import low_level_design_patterns.digitalWalletServices.service.Transaction;

public class SmsObserver implements WalletObserver{

    private String phone;

    public SmsObserver(String phone){
        this.phone = phone;
    }

    @Override
    public void onTransaction(Transaction txn) {
        System.out.println(
                "SMS ->" + phone
                + ":" + txn.getType()
                + "rupees" + txn.getAmount()
                + "| Status" + txn.getStatus()
        );
    }
}
