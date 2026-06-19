package low_level_design_patterns.splitwise.entity;

import low_level_design_patterns.splitwise.enums.SplitType;
import low_level_design_patterns.splitwise.factory.Split;

import java.util.List;
import java.util.UUID;

public class Expense {

    private String expenseId;
    private String description;
    private double amount;
    private User paidByUser;
    private List<Split> splits;
    private SplitType splitType;

    public Expense(String description, double amount, User paidByUser, List<Split> splits, SplitType splitType){
        this.expenseId = UUID.randomUUID().toString();
        this.description = description;
        this.amount = amount;
        this.paidByUser = paidByUser;
        this.splits = splits;
        this.splitType = splitType;

        splits.forEach(s -> s.calculate(amount, splits.size()));

        validate();
    }

    private void validate(){
        double total = splits.stream().
                mapToDouble(Split::getAmount)
                .sum();

        if(Math.abs(total - amount) > 0.01){
            throw new IllegalArgumentException("Splits ₹" + total + " != Expense ₹" + amount);
        }
    }

    public String getDescription() {
            return description;
    }

    public User getPaidByUser() {
        return paidByUser;
    }

    public List<Split> getSplits() {
        return splits;
    }

    public double getAmount() {
        return amount;
    }

    public String getExpenseId() {
        return expenseId;
    }
}
