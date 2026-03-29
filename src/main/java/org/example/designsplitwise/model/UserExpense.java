package org.example.designsplitwise.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class UserExpense extends BaseModel {
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    private double amount;
    @ManyToOne
    @JoinColumn(name = "expense_id")
    private Expense expense;
    @Enumerated(EnumType.STRING)
    private UserExpenseType userExpenseType;
}
