package low_level_design_patterns.splitwise.factory;

import low_level_design_patterns.splitwise.entity.User;

public abstract class Split {

    private User user;
    private double amount;

    public Split(User user) {
        this.user   = user;
        this.amount = 0.0;
    }

    public abstract void calculate(double totalAmount,
                        int totalMembers);

    public User getUser() {
        return user;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
