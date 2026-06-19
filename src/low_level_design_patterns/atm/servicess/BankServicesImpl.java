package low_level_design_patterns.atm.servicess;

import low_level_design_patterns.atm.entity.Account;
import low_level_design_patterns.atm.entity.Card;

import java.util.Map;

public class BankServicesImpl implements BankServices{

    private Map<String, Account> cardAccountMap;

    public BankServicesImpl() {
        cardAccountMap.put(
                "4111-1111-1111-1111",
                new Account("ACC001", "1234", 10000));

        cardAccountMap.put(
                "4111-2222-2222-2222",
                new Account("ACC002", "5678", 5000));
    }

    @Override
    public Account validateCard(Card card) {
        if(card.isBlocked())
            throw new RuntimeException("Card is blocked!");

        Account account = cardAccountMap.get(card.getCardNumber());

        if(account == null)
            throw new RuntimeException("Card not recognized!");

        return account;
    }

    @Override
    public boolean validatePIN(Account account, String pin) {
        return account.validatePin(pin);

    }

    @Override
    public boolean debit(Account account, double amount) {
        return account.debit(amount);
    }

    @Override
    public boolean credit(Account account, double amount) {
         account.credit(amount);
         return true;
    }

    @Override
    public double getBalance(Account account) {
        return account.getBalance();
    }

    @Override
    public void blockCard(Card card) {
        card.block();
        System.out.println("🚫 Card blocked: " + card.getCardNumber());
    }
}
