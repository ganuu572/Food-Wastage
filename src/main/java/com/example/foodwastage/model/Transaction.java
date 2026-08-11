package com.example.foodwastage.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Transaction")
public class Transaction {

    @Id
private String transactionId;
private String userId;
private String foodId;
private String ngoId;
private String status;
private String date;

    public Transaction() {}

    public Transaction(String transactionId, String userId, String foodId,
                       String ngoId, String status, String date) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.foodId = foodId;
        this.ngoId = ngoId;
        this.status = status;
        this.date = date;
    }

    // Getters & Setters
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFoodId() { return foodId; }
    public void setFoodId(String foodId) { this.foodId = foodId; }

    public String getNgoId() { return ngoId; }
    public void setNgoId(String ngoId) { this.ngoId = ngoId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
