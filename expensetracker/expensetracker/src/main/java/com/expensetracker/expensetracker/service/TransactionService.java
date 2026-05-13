package com.expensetracker.expensetracker.service;


import com.expensetracker.expensetracker.model.Transaction;

import java.util.List;


public interface TransactionService {
    Transaction addTransaction(Transaction transaction, String username);
    List<Transaction> getAllTransactions(String username);
    void deleteTransaction(Long id, String username);
}
