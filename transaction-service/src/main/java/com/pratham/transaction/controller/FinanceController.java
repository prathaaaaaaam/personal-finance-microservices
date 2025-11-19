package com.pratham.transaction.controller;

import com.pratham.transaction.dto.BudgetRequest;
import com.pratham.transaction.dto.SavingGoalRequest;
import com.pratham.transaction.dto.TransactionRequest;
import com.pratham.transaction.model.Budget;
import com.pratham.transaction.model.SavingGoal;
import com.pratham.transaction.model.Transaction;
import com.pratham.transaction.service.FinanceService;
import com.pratham.transaction.service.UserClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

    @Autowired
    private FinanceService financeService;

    @Autowired
    private UserClient userClient;

    @PostMapping("/transactions")
    public ResponseEntity<?> addTransaction(Authentication auth,
                                            @RequestBody TransactionRequest request) {
        Long userId = userClient.getCurrentUserId(auth);
        Transaction tx = financeService.addTransaction(userId, request);
        return ResponseEntity.ok(tx);
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(Authentication auth) {
        Long userId = userClient.getCurrentUserId(auth);
        return ResponseEntity.ok(financeService.getTransactionsForUser(userId));
    }

    @PostMapping("/budget")
    public ResponseEntity<Budget> createOrUpdateBudget(Authentication auth,
                                                       @RequestBody BudgetRequest request) {
        Long userId = userClient.getCurrentUserId(auth);
        return ResponseEntity.ok(financeService.createOrUpdateBudget(userId, request));
    }

    @GetMapping("/goals")
    public ResponseEntity<List<SavingGoal>> getGoals(Authentication auth) {
        Long userId = userClient.getCurrentUserId(auth);
        return ResponseEntity.ok(financeService.getGoals(userId));
    }

    @PostMapping("/goals")
    public ResponseEntity<SavingGoal> createGoal(Authentication auth,
                                                 @RequestBody SavingGoalRequest request) {
        Long userId = userClient.getCurrentUserId(auth);
        return ResponseEntity.ok(financeService.createGoal(userId, request));
    }

    @PutMapping("/goals/{goalId}/progress")
    public ResponseEntity<SavingGoal> updateGoal(@PathVariable Long goalId,
                                                 @RequestParam BigDecimal currentAmount) {
        return ResponseEntity.ok(financeService.updateGoalProgress(goalId, currentAmount));
    }

    @GetMapping("/summary/monthly")
    public ResponseEntity<BigDecimal> getMonthlyNet(Authentication auth,
                                                    @RequestParam int month,
                                                    @RequestParam int year) {
        Long userId = userClient.getCurrentUserId(auth);
        return ResponseEntity.ok(financeService.getMonthlyNetForUser(userId, month, year));
    }
}
