package low_level_design_patterns.atm.states;

import low_level_design_patterns.atm.ATM;
import low_level_design_patterns.atm.entity.Card;
import low_level_design_patterns.atm.enums.TransactionType;

public abstract class ATMStates {

    public abstract void insertCard(ATM atm, Card card);
    public abstract void enterPIN(ATM atm, String pin);
    public abstract void selectTransaction(ATM atm,
                           TransactionType type);
    public abstract void withdraw(ATM atm, double amount);
    public abstract void deposit(ATM atm, double amount);
    public abstract void checkBalance(ATM atm);
    public abstract void ejectCard(ATM atm);

}
