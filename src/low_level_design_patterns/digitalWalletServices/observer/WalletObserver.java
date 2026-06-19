package low_level_design_patterns.digitalWalletServices.observer;

import low_level_design_patterns.digitalWalletServices.service.Transaction;

public interface WalletObserver {
    void onTransaction(Transaction txn);
}
