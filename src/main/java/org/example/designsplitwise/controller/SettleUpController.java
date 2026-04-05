package org.example.designsplitwise.controller;

import org.example.designsplitwise.dto.ResponseStatus;
import org.example.designsplitwise.dto.SettleUpGroupRequestDTO;
import org.example.designsplitwise.dto.SettleUpGroupResponseDTO;
import org.example.designsplitwise.model.Transaction;
import org.example.designsplitwise.service.SettleUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class SettleUpController {
    @Autowired
    SettleUpService settleUpService;

    public SettleUpGroupResponseDTO settleUpGroup(SettleUpGroupRequestDTO requestDTO) {
        SettleUpGroupResponseDTO responseDTO = new SettleUpGroupResponseDTO();
        try {
            List<Transaction> transactions = settleUpService.settleUpGroup(requestDTO.getGroupId());

            responseDTO.setTransactions(transactions);
            responseDTO.setStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            responseDTO.setStatus(ResponseStatus.FAILURE);
            responseDTO.setFailureMessage(e.getMessage());
        }

        return responseDTO;
    }
}
