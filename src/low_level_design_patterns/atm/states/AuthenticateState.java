package low_level_design_patterns.atm.states;

import low_level_design_patterns.atm.ATM;
import low_level_design_patterns.atm.entity.Card;
import low_level_design_patterns.atm.enums.TransactionType;

public class AuthenticateState extends ATMStates{
    @Override
    public void insertCard(ATM atm, Card card) {
    }

    @Override
    public void enterPIN(ATM atm, String pin) {
    }

    @Override
    public void selectTransaction(ATM atm, TransactionType type) {
        System.out.println("✅ Transaction selected: " + type);
        atm.setState(
                atm.getTransactionState());

    }

    @Override
    public void withdraw(ATM atm, double amount) {
        selectTransaction(atm, TransactionType.WITHDRAW);
        atm.withdraw(amount);
    }

    @Override
    public void deposit(ATM atm, double amount) {
        selectTransaction(atm,
                TransactionType.DEPOSIT);
        atm.deposit(amount);
    }

    @Override
    public void checkBalance(ATM atm) {
        selectTransaction(atm,TransactionType.BALANCE_CHECK);
        double balance = atm.getCurrentCard().getAccount().getBalance();
        System.out.println(
                "💰 Balance: ₹" + balance);
    }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println(
                "👋 Thank you! Card ejected.");
        atm.clearCard();
        atm.setState(atm.getIdleState());
    }
}
