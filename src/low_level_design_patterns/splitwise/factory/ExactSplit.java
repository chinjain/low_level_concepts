package low_level_design_patterns.splitwise.factory;

import low_level_design_patterns.splitwise.entity.User;

public class ExactSplit extends Split{

    public ExactSplit(User user,double amount) {
        super(user);
        setAmount(amount);
    }

    @Override
   public void calculate(double totalAmount, int totalMembers) {
        //already set kar rhaha hn

    }
}
