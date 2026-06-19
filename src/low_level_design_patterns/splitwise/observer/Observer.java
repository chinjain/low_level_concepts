package low_level_design_patterns.splitwise.observer;

import low_level_design_patterns.splitwise.entity.Expense;

public interface Observer {

    void update(Expense expense);
}
