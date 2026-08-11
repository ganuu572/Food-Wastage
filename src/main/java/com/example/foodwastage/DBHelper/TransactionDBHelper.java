package com.example.foodwastage.DBHelper;

import com.example.foodwastage.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionDBHelper {

    @Autowired
    private MongoTemplate mongoTemplate;

    // Get All Transactions
    public List<Transaction> getAll() {
        return mongoTemplate.findAll(Transaction.class);
    }

    // Get Transaction By ID
    public Transaction getById(String id) {
        return mongoTemplate.findById(id, Transaction.class);
    }

    // Add Transaction
    public Transaction add(Transaction transaction) {
        return mongoTemplate.save(transaction);
    }

    // Update Transaction
    public Transaction update(String id, Transaction transaction) {
        transaction.setTransactionId(id);
        return mongoTemplate.save(transaction);
    }

    // Delete Transaction
    public boolean delete(String id) {

        Transaction transaction = mongoTemplate.findById(id, Transaction.class);

        if (transaction != null) {
            mongoTemplate.remove(transaction);
            return true;
        }

        return false;
    }
}