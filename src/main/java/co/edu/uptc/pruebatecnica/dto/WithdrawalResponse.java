package co.edu.uptc.pruebatecnica.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WithdrawalResponse {
    private boolean success;
    private String message;
    private Double amount;
    private Double newBalance;
    private List<Bill> bills;

    @Data
    @AllArgsConstructor
    public static class Bill {
        private int denomination;
        private int count;
    }
}
