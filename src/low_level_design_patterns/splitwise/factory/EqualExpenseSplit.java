package low_level_design_patterns.splitwise.factory;

import low_level_design_patterns.splitwise.entity.User;

public class EqualExpenseSplit extends Split{


    public EqualExpenseSplit(User user) {
        super(user);
    }

    @Override
   public void calculate(double totalAmount, int totalMembers) {
        setAmount(totalAmount/totalMembers);
    }
}
