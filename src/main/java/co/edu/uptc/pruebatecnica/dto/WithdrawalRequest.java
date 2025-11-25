package co.edu.uptc.pruebatecnica.dto;

import lombok.Data;

@Data
public class WithdrawalRequest {
    private Long userId;
    private Double amount;
}
