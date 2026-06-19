package low_level_design_patterns.atm.entity;

public class Account {
    private String accountNumber;
    private String pin;
    private double balance;

    public Account(String accountNumber,
                   String pin,
                   double balance) {
        this.accountNumber = accountNumber;
        this.pin           = pin;
        this.balance       = balance;
    }

    public boolean validatePin(String pin){
        return this.pin.equals(pin);
    }


    public synchronized boolean debit(double amount){
        if(balance < amount)
            return false;

        balance -= amount;
        return true;
    }

    public synchronized void credit(
            double amount) {
        balance += amount;
    }


    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
