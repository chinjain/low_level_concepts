package low_level_design_patterns.splitwise.entity;

import low_level_design_patterns.splitwise.factory.Split;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Group {

    private String groupId;
    private String groupName;
    private List<Expense> expenses;
    private List<User> members;

    public Group(String name) {
        this.groupId  = UUID.randomUUID()
                .toString();
        this.groupName     = name;
        this.members  = new ArrayList<>();
        this.expenses = new ArrayList<>();
    }


    public void addMember(User user){
        members.add(user);
        System.out.println(user.getName() + " user added to " + this.groupName);
    }

    public void addExpense(Expense expense){
        expenses.add(expense);
        System.out.println(
                "✅ Expense added: " + expense.getDescription() + " ₹" + expense.getAmount()
                        + " by " + expense.getPaidByUser().getName());
    }

    public String getGroupId() {
        return groupId;
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public List<User> getMembers() {
        return members;
    }
}
