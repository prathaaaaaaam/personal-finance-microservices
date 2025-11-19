package com.pratham.transaction.service;

import com.pratham.transaction.dto.BudgetRequest;
import com.pratham.transaction.dto.SavingGoalRequest;
import com.pratham.transaction.dto.TransactionRequest;
import com.pratham.transaction.model.Budget;
import com.pratham.transaction.model.SavingGoal;
import com.pratham.transaction.model.Transaction;
import com.pratham.transaction.repository.BudgetRepository;
import com.pratham.transaction.repository.SavingGoalRepository;
import com.pratham.transaction.repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class FinanceService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private SavingGoalRepository savingGoalRepository;

    public Transaction addTransaction(Long userId, TransactionRequest request) {
        Transaction tx = new Transaction();
        tx.setUserId(userId);
        tx.setType(request.getType());
        tx.setCategory(request.getCategory());
        tx.setAmount(request.getAmount());
        tx.setDate(request.getDate() != null ? request.getDate() : LocalDate.now());
        tx.setDescription(request.getDescription());
        Transaction saved = transactionRepository.save(tx);

        // Update budget spent
        YearMonth ym = YearMonth.from(tx.getDate());
        Budget budget = budgetRepository
                .findByUserIdAndMonthAndYear(userId, ym.getMonthValue(), ym.getYear())
                .orElse(null);
        if (budget != null && "EXPENSE".equalsIgnoreCase(tx.getType())) {
            BigDecimal newSpent = budget.getSpentAmount().add(tx.getAmount());
            budget.setSpentAmount(newSpent);
            budgetRepository.save(budget);
        }

        return saved;
    }

    public List<Transaction> getTransactionsForUser(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    public Budget createOrUpdateBudget(Long userId, BudgetRequest request) {
        Budget budget = budgetRepository
                .findByUserIdAndMonthAndYear(userId, request.getMonth(), request.getYear())
                .orElse(new Budget());
        budget.setUserId(userId);
        budget.setMonth(request.getMonth());
        budget.setYear(request.getYear());
        budget.setLimitAmount(request.getLimitAmount());
        if (budget.getSpentAmount() == null) {
            budget.setSpentAmount(BigDecimal.ZERO);
        }
        return budgetRepository.save(budget);
    }

    public List<SavingGoal> getGoals(Long userId) {
        return savingGoalRepository.findByUserId(userId);
    }

    public SavingGoal createGoal(Long userId, SavingGoalRequest request) {
        SavingGoal goal = new SavingGoal();
        goal.setUserId(userId);
        goal.setName(request.getName());
        goal.setTargetAmount(request.getTargetAmount());
        goal.setTargetDate(request.getTargetDate());
        return savingGoalRepository.save(goal);
    }

    public SavingGoal updateGoalProgress(Long goalId, BigDecimal newAmount) {
        SavingGoal goal = savingGoalRepository.findById(goalId)
                .orElseThrow(() -> new IllegalArgumentException("Goal not found"));
        goal.setCurrentAmount(newAmount);
        return savingGoalRepository.save(goal);
    }

    public BigDecimal getMonthlyNetForUser(Long userId, int month, int year) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.plusMonths(1).minusDays(1);
        List<Transaction> txs = transactionRepository.findByUserIdAndDateBetween(userId, start, end);
        BigDecimal net = BigDecimal.ZERO;
        for (Transaction tx : txs) {
            if ("INCOME".equalsIgnoreCase(tx.getType())) {
                net = net.add(tx.getAmount());
            } else if ("EXPENSE".equalsIgnoreCase(tx.getType())) {
                net = net.subtract(tx.getAmount());
            }
        }
        return net;
    }
}
