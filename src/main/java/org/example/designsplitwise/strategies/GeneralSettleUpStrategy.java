package org.example.designsplitwise.strategies;

import org.example.designsplitwise.model.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Component("generalSettleUpStrategy")
public class GeneralSettleUpStrategy implements SettleUpStrategy {
    @Override
    public List<Transaction> settleUp(List<Expense> expenses) {
        HashMap<User, Double> netBalances = new HashMap<>();
        for(Expense expense : expenses) {
            for(UserExpense userExpense : expense.getUserExpenses()) {
                User user = userExpense.getUser();
                double amount = userExpense.getAmount();
                if(userExpense.getUserExpenseType() == UserExpenseType.OWED) {
                    amount = -amount;
                }
                netBalances.put(user, netBalances.getOrDefault(user, 0.0) + amount);
            }
        }

        List<Transaction> transactions = new ArrayList<>();
        List<User> users = new ArrayList<>(netBalances.keySet());
        for(int i=0;i<users.size()-1;i++) {
            User currentUser = users.get(i);
            User nextUser = users.get(i+1);
            double currentBalance = netBalances.get(currentUser);

            Transaction transaction = new Transaction();
            if(netBalances.get(currentUser) < 0) {
                transaction.setPayer(currentUser);
                transaction.setPayee(nextUser);
                transaction.setAmount(-currentBalance);
            } else {
                transaction.setPayer(nextUser);
                transaction.setPayee(currentUser);
                transaction.setAmount(currentBalance);
            }
            transactions.add(transaction);
            netBalances.put(nextUser, netBalances.get(nextUser) + currentBalance);
            netBalances.put(currentUser, 0.0);
        }

        return transactions;
    }
}
