package org.example.designsplitwise.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
public class Expense extends BaseModel {
    private String description;
    private double amount;
    @OneToMany(mappedBy = "expense")
    private List<UserExpense> userExpenses;
    @Enumerated(EnumType.STRING)
    private ExpenseType expenseType;
    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;
}
