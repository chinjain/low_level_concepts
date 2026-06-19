package low_level_design_patterns.atm.states;

import low_level_design_patterns.atm.ATM;
import low_level_design_patterns.atm.entity.Account;
import low_level_design_patterns.atm.entity.Card;
import low_level_design_patterns.atm.enums.TransactionType;

public class CardInsertedState extends ATMStates {
    private static final int MAX_ATTEMPTS = 3;

    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("❌ Card already inserted.");
    }

    @Override
    public void enterPIN(ATM atm, String pin) {
        Card card = atm.getCurrentCard();
        Account account = card.getAccount();

        if(account.validatePin(pin)){
            card.resetFailedAttempts();
            atm.setState(atm.getAuthenticatedState());
            System.out.println("Pin validation success");
        }else{
            card.incrementFailedAttempts();
            int rem = MAX_ATTEMPTS - card.getFailedAttempts();

            System.out.println("❌ Wrong PIN. "
                            + rem + " attempts left.");

            if(card.getFailedAttempts() > MAX_ATTEMPTS){
                card.block();
                System.out.println(
                        "🚫 Card blocked!");
                ejectCard(atm);
            }

        }

    }

    @Override
    public void selectTransaction(ATM atm, TransactionType type) {

    }

    @Override
    public void withdraw(ATM atm, double amount) {

    }

    @Override
    public void deposit(ATM atm, double amount) {

    }

    @Override
    public void checkBalance(ATM atm) {

    }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println(
                "👋 Card ejected.");
        atm.clearCard();
        atm.setState(atm.getIdleState());
    }
}
