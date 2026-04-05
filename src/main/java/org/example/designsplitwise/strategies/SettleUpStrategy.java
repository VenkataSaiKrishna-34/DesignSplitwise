package org.example.designsplitwise.strategies;

import org.example.designsplitwise.model.Expense;
import org.example.designsplitwise.model.Transaction;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface SettleUpStrategy {
    List<Transaction> settleUp(List<Expense> expenses);
}
