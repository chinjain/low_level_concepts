package low_level_design_patterns.digitalWalletServices.entity;

import java.util.UUID;

public class Wallet {
    private String walletId;
    private String userId;
    private double balance;

    public Wallet(String userId){
        walletId = UUID.randomUUID().toString();
        this.userId = userId;
        this.balance = 0.0;
    }

    public synchronized void credit(double amount){
        balance += amount;
    }

    public synchronized boolean debit(double amount){
        if(balance < amount)
            return false;

        balance -= amount;
        return true;
    }

    public String getWalletId() { return walletId; }
    public String getUserId()   { return userId; }
    public double getBalance()  { return balance; }

}
