package co.edu.uptc.pruebatecnica.controller;

import co.edu.uptc.pruebatecnica.dto.WithdrawalRequest;
import co.edu.uptc.pruebatecnica.dto.WithdrawalResponse;
import co.edu.uptc.pruebatecnica.service.WithdrawalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class WithdrawalController {

    @Autowired
    private WithdrawalService withdrawalService;

    @PostMapping("/withdraw")
    public ResponseEntity<WithdrawalResponse> withdraw(@RequestBody WithdrawalRequest request){
        WithdrawalResponse response = withdrawalService.processWithdrawal(request);
        return ResponseEntity.ok(response);
    }
}
