package org.example.designsplitwise.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.designsplitwise.model.Transaction;

import java.util.List;

@Getter
@Setter
public class SettleUpGroupResponseDTO {
    private ResponseStatus status;
    private String failureMessage;
    private List<Transaction> transactions;
}
