package low_level_design_patterns.digitalWalletServices.service;

public interface PaymentStrategy {
    boolean pay(double amount);
}
