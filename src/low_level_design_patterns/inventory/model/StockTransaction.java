package low_level_design_patterns.inventory.model;

import low_level_design_patterns.inventory.enums.TransactionType;

import java.time.LocalDateTime;
import java.util.UUID;

public class StockTransaction {

    private String txnId;
    private String productId;
    private TransactionType type;
    private int quantity;
    private LocalDateTime timeStamp;


    public StockTransaction(String productId, TransactionType transactionType, int qty){
        this.txnId = UUID.randomUUID().toString();
        this.productId = productId;
        this.type = transactionType;
        this.quantity = qty;
        this.timeStamp = LocalDateTime.now();

    }


    public String getProductId()       { return productId; }
    public TransactionType getType()   { return type; }
    public int getQuantity()           { return quantity; }
    public LocalDateTime getTimestamp(){ return timeStamp; }
}
