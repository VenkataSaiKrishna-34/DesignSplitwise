package org.example.designsplitwise.strategies;

import org.example.designsplitwise.model.Expense;
import org.example.designsplitwise.model.Transaction;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component("generalSettleUpStrategy")
public class GeneralSettleUpStrategy implements SettleUpStrategy {
    @Override
    public List<Transaction> settleUp(List<Expense> expenses) {
        // Implement the logic to settle up expenses in a general way
        // This could involve calculating net balances for each user and creating transactions accordingly
        return new ArrayList<>();
    }
}
