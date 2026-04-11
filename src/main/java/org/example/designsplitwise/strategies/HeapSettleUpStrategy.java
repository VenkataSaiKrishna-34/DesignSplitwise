package org.example.designsplitwise.strategies;

import org.example.designsplitwise.model.*;
import org.springframework.stereotype.Component;

import java.util.*;

@Component("heapSettleUpStrategy")
public class HeapSettleUpStrategy implements SettleUpStrategy {
    @Override
    public List<Transaction> settleUp(List<Expense> expenses) {
        HashMap<User, Double> netBalances = new HashMap<>();
        for(Expense expense : expenses) {
            for (UserExpense userExpense : expense.getUserExpenses()) {
                User user = userExpense.getUser();
                double amount = userExpense.getAmount();
                if (userExpense.getUserExpenseType() == UserExpenseType.OWED) {
                    amount = -amount;
                }
                netBalances.put(user, netBalances.getOrDefault(user, 0.0) + amount);
            }
        }

        PriorityQueue<Balance> paidPQ = new PriorityQueue<>((a,b) -> Double.compare(b.getAmount(), a.getAmount()));
        PriorityQueue<Balance> owedPQ = new PriorityQueue<>((a,b) -> Double.compare(b.getAmount(), a.getAmount()));

        for (Map.Entry<User, Double> entry : netBalances.entrySet()) {
            User user = entry.getKey();
            double net = entry.getValue();

            Balance balance = new Balance(user, Math.abs(net));
            if (net > 0) {
                paidPQ.offer(balance);
            } else if (net < 0) {
                owedPQ.offer(balance);
            }
        }

        List<Transaction> transactions = new ArrayList<>();
        while(!paidPQ.isEmpty() && !owedPQ.isEmpty()) {
            Balance paidUserBalance = paidPQ.poll();
            Balance owedUserBalance = owedPQ.poll();
            double transactionAmount = Math.min(paidUserBalance.getAmount(), owedUserBalance.getAmount());

            if(paidUserBalance.getAmount() > owedUserBalance.getAmount()) {
                paidPQ.add(new Balance(paidUserBalance.getUser(), paidUserBalance.getAmount() - transactionAmount));
            } else if(paidUserBalance.getAmount() < owedUserBalance.getAmount()) {
                owedPQ.add(new Balance(owedUserBalance.getUser(), owedUserBalance.getAmount() - transactionAmount));
            }

            Transaction transaction = new Transaction();
            transaction.setPayee(paidUserBalance.getUser());
            transaction.setPayer(owedUserBalance.getUser());
            transaction.setAmount(transactionAmount);
            transactions.add(transaction);
        }

        return transactions;
    }
}
