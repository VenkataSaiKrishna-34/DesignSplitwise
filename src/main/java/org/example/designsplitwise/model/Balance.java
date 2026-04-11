package org.example.designsplitwise.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Balance {
    private User user;
    private double amount;

    public Balance(User user, double amount) {
        this.user = user;
        this.amount = amount;
    }
}
