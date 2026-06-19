package low_level_design_patterns.digitalWalletServices.service;

import low_level_design_patterns.digitalWalletServices.enums.TransactionStatus;
import low_level_design_patterns.digitalWalletServices.enums.TransactionType;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private String txnId;
    private String walletId;
    private TransactionType type;
    private double amount;
    private TransactionStatus status;
    private String description;
    private LocalDateTime createdAt;
    private String idempotencyKey;

    public Transaction(String walletId, TransactionType type, double amount, String description, String idempotencyKey){
        txnId = "TXNP_LLD" + UUID.randomUUID().toString().substring(0,11).toUpperCase();
        this.walletId = walletId;
        this.type = type;
        this.amount = amount;
        this.status = TransactionStatus.PENDING;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.idempotencyKey = idempotencyKey;
    }

    public void markSuccess(){
        this.status = TransactionStatus.SUCCESS;
    }

    public void markFail(){
        this.status = TransactionStatus.FAILED;
    }

    public double getAmount() {
        return amount;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public TransactionType getType() {
        return type;
    }

    public String getWalletId() {
        return walletId;
    }

    public String getTxnId() {
        return txnId;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }
}
