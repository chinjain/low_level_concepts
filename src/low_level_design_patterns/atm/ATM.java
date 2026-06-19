package low_level_design_patterns.atm;

import low_level_design_patterns.atm.entity.Card;
import low_level_design_patterns.atm.enums.TransactionType;
import low_level_design_patterns.atm.states.ATMStates;
import low_level_design_patterns.atm.states.AuthenticateState;
import low_level_design_patterns.atm.states.CardInsertedState;
import low_level_design_patterns.atm.states.IdleState;
import low_level_design_patterns.atm.states.TransactionState;

public class ATM {

    private static volatile ATM instance;

    private ATMStates currentState;
    private CashInventory cashInventory;
    private Card currentCard;

    private ATMStates idleState;
    private ATMStates cardInsertedState;
    private ATMStates authenticatedState;
    private ATMStates transactionState;

    private ATM(){
        this.cashInventory = new CashInventory();

        this.idleState = new IdleState();
        this.cardInsertedState = new CardInsertedState();
        this.transactionState = new TransactionState();
        this.authenticatedState = new AuthenticateState();

        this.currentState = idleState;
    }

    public static ATM getInstance() {
        if (instance == null) {
            synchronized (ATM.class) {
                if (instance == null) {
                    instance = new ATM();
                }
            }
        }
        return instance;
    }

    public void insertCard(Card card){
        currentState.insertCard(this, card);
    }

    public void enterPin(String pin){
        currentState.enterPIN(this, pin);
    }

    public void selectTransaction(TransactionType type) {
        currentState.selectTransaction(this, type);
    }

    public void withdraw(double amount) {
        currentState.withdraw(this, amount);
    }

    public void deposit(double amount) {
        currentState.deposit(this, amount);
    }

    public void checkBalance() {
        currentState.checkBalance(this);
    }

    public void ejectCard() {
        currentState.ejectCard(this);
    }

    public ATMStates getIdleState() {
        return idleState;
    }

    public ATMStates getCardInsertedState() {
        return cardInsertedState;
    }

    public ATMStates getAuthenticatedState() {
        return authenticatedState;
    }

    public ATMStates getTransactionState() {
        return transactionState;
    }

    public CashInventory getCashInventory() {
        return cashInventory;
    }

    public Card getCurrentCard() {
        return currentCard;
    }

    // ── Setters ───────────────────────────

    public void setState(ATMStates state) {
        this.currentState = state;
    }

    public void setCurrentCard(Card card) {
        this.currentCard = card;
    }

    public void clearCard() {
        this.currentCard = null;
    }

}
