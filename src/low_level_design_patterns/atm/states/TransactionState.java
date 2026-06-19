package low_level_design_patterns.atm.states;

import low_level_design_patterns.atm.ATM;
import low_level_design_patterns.atm.entity.Account;
import low_level_design_patterns.atm.entity.Card;
import low_level_design_patterns.atm.enums.TransactionType;

import java.util.Map;

public class TransactionState extends ATMStates{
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

        Account account = atm.getCurrentCard()
                .getAccount();

        if (amount <= 0
                || amount % 100 != 0) {
            System.out.println(
                    "❌ Invalid amount: ₹" + amount
                            + " (must be multiple of ₹100)");
            atm.setState(
                    atm.getAuthenticatedState());
            return;
        }

        if (account.getBalance() < amount) {
            System.out.println(
                    "❌ Insufficient balance: ₹"
                            + account.getBalance());
            atm.setState(
                    atm.getAuthenticatedState());
            return;
        }

        if (!atm.getCashInventory()
                .canDispense(amount)) {
            System.out.println(
                    "❌ ATM has insufficient cash");
            atm.setState(
                    atm.getAuthenticatedState());
            return;
        }

        account.debit(amount);

        Map<Integer, Integer> notes =
                atm.getCashInventory()
                        .dispense(amount);

        System.out.println(
                "✅ Dispensing ₹" + amount + ":");
        notes.forEach((denom, count) ->
                System.out.println(
                        "   ₹" + denom
                                + " × " + count));

        atm.setState(
                atm.getAuthenticatedState());

    }

    @Override
    public void deposit(ATM atm, double amount) {

        if (amount <= 0) {
            System.out.println(
                    "❌ Invalid amount: ₹" + amount);
            atm.setState(
                    atm.getAuthenticatedState());
            return;
        }

        Account account = atm.getCurrentCard()
                .getAccount();
        account.credit(amount);

        atm.getCashInventory()
                .addCash(100, (int)(amount / 100));

        atm.setState(
                atm.getAuthenticatedState());

    }

    @Override
    public void checkBalance(ATM atm) {

    }

    @Override
    public void ejectCard(ATM atm) {

    }
}
