package low_level_design_patterns.atm.entity;

public class Card {

    private String cardNumber;
    private boolean isBlocked;
    private int failedAttempts;
    private Account account;

    public Card(String cardNumber,Account account) {
        this.cardNumber     = cardNumber;
        this.isBlocked      = false;
        this.failedAttempts = 0;
        this.account =account;
    }

    public void incrementFailedAttempts() {
        failedAttempts++;
    }

    public void resetFailedAttempts() {
        failedAttempts = 0;
    }

    public void block() {
        isBlocked = true;
    }

    public Account getAccount() {
        return account;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }
}
