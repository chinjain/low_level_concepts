package low_level_design_patterns.splitwise.factory;

import low_level_design_patterns.splitwise.entity.User;

public class PercentageExpenseSplit extends Split{

    private double percentage;

    public PercentageExpenseSplit(User user, double percentage) {
        super(user);
        this.percentage = percentage;
    }


    public double getPercentage() {
        return percentage;
    }

    @Override
    public void calculate(double totalAmount, int totalMembers) {
       setAmount(totalAmount * percentage / 100);
    }
}
