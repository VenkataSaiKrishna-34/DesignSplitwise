package org.example.designsplitwise.service;

import org.example.designsplitwise.model.Expense;
import org.example.designsplitwise.model.Group;
import org.example.designsplitwise.model.Transaction;
import org.example.designsplitwise.repository.ExpenseRepository;
import org.example.designsplitwise.repository.GroupRepository;
import org.example.designsplitwise.strategies.SettleUpStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SettleUpService {
    GroupRepository groupRepository;
    ExpenseRepository expenseRepository;

    @Autowired
    @Qualifier("heapSettleUpStrategy")
    SettleUpStrategy settleUpStrategy;

    @Autowired
    public SettleUpService(GroupRepository groupRepository, ExpenseRepository expenseRepository) {
        this.groupRepository = groupRepository;
        this.expenseRepository = expenseRepository;
    }

    public List<Transaction> settleUpGroup(long groupId) {
        /*
          * Check the groupId is valid or not. If not valid, throw an exception.
          * then settleup the group by using a strategy
          * In side the strategy:
          *     Get all the expenses of the group
          *     Calculate the net amount for each user.
          *     Create transactions based on the net amount. If the net amount is positive, then the user is a payee, if the net amount is negative, then the user is a payer.
          *     calculate the min no of transactions and return it.
         */

        Optional<Group> groupOptional = groupRepository.findById(groupId);
        if(groupOptional.isEmpty()) {
            throw new RuntimeException("Group not found");
        }

        List<Expense> expenses = expenseRepository.findAllByGroupId(groupId);

        return settleUpStrategy.settleUp(expenses);
    }
}
