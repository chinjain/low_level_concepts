package low_level_design_patterns.atm.servicess;

import low_level_design_patterns.atm.entity.Account;
import low_level_design_patterns.atm.entity.Card;

public interface BankServices {

    Account validateCard(Card card);
    boolean validatePIN(Account account,
                        String pin);
    boolean debit(Account account,
                  double amount);
    boolean credit(Account account,
                   double amount);
    double getBalance(Account account);
    void blockCard(Card card);
}