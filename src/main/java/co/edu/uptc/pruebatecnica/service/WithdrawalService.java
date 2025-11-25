package co.edu.uptc.pruebatecnica.service;

import co.edu.uptc.pruebatecnica.dto.WithdrawalRequest;
import co.edu.uptc.pruebatecnica.dto.WithdrawalResponse;
import co.edu.uptc.pruebatecnica.model.User;
import co.edu.uptc.pruebatecnica.model.WithdrawalAttempt;
import co.edu.uptc.pruebatecnica.repository.UserRepository;
import co.edu.uptc.pruebatecnica.repository.WithdrawalAttemptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class WithdrawalService {
    @Autowired
    UserRepository userRepository;

    @Autowired
    private WithdrawalAttemptRepository attemptRepository;

    private static final int[] DENOMINATIONS = {50000, 20000, 10000, 5000, 2000, 1000};

    @Transactional
    public WithdrawalResponse processWithdrawal(WithdrawalRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Double amount = request.getAmount();

        if (amount < 1000 || amount > 2000000) {
            return new WithdrawalResponse(false, "El monto debe estar entre $1,000 y $2,000,000",
                    amount, user.getBalance(), null);
        }

        if (user.getBalance() < amount) {
            saveAttempt(user, amount, "FONDOS_INSUFICIENTES");
            return new WithdrawalResponse(false, "Fondos insuficientes", amount, user.getBalance(), null);
        }

        List<WithdrawalResponse.Bill> bills = calculateBills(amount);

        if (bills == null) {
            return new WithdrawalResponse(false,
                    "No es posible entregar esta cantidad con las denominaciones disponibles", amount,
                    user.getBalance(), null);
        }

        user.setBalance(user.getBalance() - amount);
        userRepository.save(user);

        saveAttempt(user, amount, "RETIRO_EXITOSO");

        return new WithdrawalResponse(true, "Retiro exito", amount, user.getBalance(), bills);
    }

    private List<WithdrawalResponse.Bill> calculateBills(Double amount) {
        List<WithdrawalResponse.Bill> bills = new ArrayList<>();
        int remaining = amount.intValue();

        for (int denomination : DENOMINATIONS) {
            if (remaining >= denomination) {
                int count  = remaining / denomination;
                bills.add(new WithdrawalResponse.Bill(denomination, count));
                remaining %= denomination;
            }
        }

        return remaining == 0 ? bills : null;
    }

    private  void saveAttempt(User user, Double amount, String status) {
        WithdrawalAttempt attempt = new WithdrawalAttempt();
        attempt.setUser(user);
        attempt.setDate(LocalDateTime.now());
        attempt.setAmount(amount);
        attempt.setStatus(status);
        attemptRepository.save(attempt);
    }
}
