package low_level_design_patterns.atm;

import low_level_design_patterns.atm.entity.Account;
import low_level_design_patterns.atm.entity.Card;
import low_level_design_patterns.atm.enums.TransactionType;

public class Main {
    public static void main(String[] args) {

        ATM atm = ATM.getInstance();

        Account account1 = new Account(
                "ACC001", "1234", 10000);
        Card card1 = new Card(
                "4111-1111-1111-1111", account1);

        Account account2 = new Account(
                "ACC002", "5678", 500);
        Card card2 = new Card(
                "4111-2222-2222-2222", account2);

        System.out.println("\n═══ FLOW 1: Happy Path ═══");

        atm.insertCard(card1);
        atm.enterPin("1234");
        atm.checkBalance();
        atm.selectTransaction(TransactionType.WITHDRAW);
        atm.withdraw(3500);
        atm.checkBalance();
        atm.ejectCard();
    }
}
