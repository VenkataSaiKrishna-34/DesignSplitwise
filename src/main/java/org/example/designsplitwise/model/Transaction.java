package org.example.designsplitwise.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Transaction {
    private User payer;
    private User payee;
    private double amount;
}