package low_level_design_patterns.atm.states;

import low_level_design_patterns.atm.ATM;
import low_level_design_patterns.atm.entity.Card;
import low_level_design_patterns.atm.enums.TransactionType;

public class IdleState extends ATMStates{
    @Override
    public void insertCard(ATM atm, Card card) {
        if(card.isBlocked()){
            System.out.println(
                    "❌ Card is blocked!");
            return;
        }

        atm.setCurrentCard(card);
        atm.setState(atm.getCardInsertedState());
        System.out.println("✅ Card inserted: " + card.getCardNumber() + " | Enter PIN.");
    }

    @Override
    public void enterPIN(ATM atm, String pin) {
        System.out.println("❌ Insert card first.");

    }

    @Override
    public void selectTransaction(ATM atm, TransactionType type) {
        System.out.println("❌ Insert card first.");

    }

    @Override
    public void withdraw(ATM atm, double amount) {
        System.out.println("❌ Insert card first.");
    }

    @Override
    public void deposit(ATM atm, double amount) {
        System.out.println("❌ Insert card first.");
    }

    @Override
    public void checkBalance(ATM atm) {
        System.out.println("❌ Insert card first.");
    }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println("❌ Insert card first.");
    }
}
