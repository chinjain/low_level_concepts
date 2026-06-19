package low_level_design_patterns.digitalWalletServices.service;

import low_level_design_patterns.digitalWalletServices.entity.User;
import low_level_design_patterns.digitalWalletServices.entity.Wallet;
import low_level_design_patterns.digitalWalletServices.enums.TransactionType;
import low_level_design_patterns.digitalWalletServices.observer.SmsObserver;
import low_level_design_patterns.digitalWalletServices.observer.WalletObserver;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class WalletService {
    private static volatile WalletService instance;

    private Map<String, Wallet> wallets = new ConcurrentHashMap<>();
    private Map<String, User> users = new ConcurrentHashMap<>();
    private List<Transaction> transactions = new ArrayList<>();
    private Set<String> idempotencyKeys = new HashSet<>();
    private List<WalletObserver> observers = new ArrayList<>();

    private WalletService(){}

    public WalletService getInstance(){
        if(instance == null){
            synchronized (WalletService.class){
                if (instance == null) {
                    instance = new WalletService();
                }
            }
        }
        return instance;
    }

    public Wallet createWallet(User user){
        return null;
    }

    public Transaction addMoney(String walletId, PaymentStrategy paymentStrategy, String idempotencyKey, double amount){
        Wallet wallet = wallets.get(walletId);
        Transaction transaction = new Transaction(walletId, TransactionType.ADD_MONEY,amount,"Money adding to " + wallet.getUserId(),idempotencyKey);
        wallet.credit(amount);
        transactions.add(transaction);
        observers.add(new SmsObserver(wallet.getUserId()));
        paymentStrategy.pay(amount);
        return null;
    }

    public Transaction transfer(String fromWalletId, String toWalletId, double amount, String idempotencyKey) {
        return null;
    }

    public Transaction pay(String walletId, double amount, String merchantId, String idempotencyKey) {
        return null;
    }
}
