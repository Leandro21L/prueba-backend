package co.edu.uptc.pruebatecnica.repository;

import co.edu.uptc.pruebatecnica.model.WithdrawalAttempt;
import co.edu.uptc.pruebatecnica.model.WithdrawalReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Objects;

public interface WithdrawalAttemptRepository extends JpaRepository<WithdrawalAttempt, Long> {
    @Query(value = """
        SELECT 
            u.name,
            COUNT(w.id),
            COALESCE(MAX(CASE WHEN w.status = 'RETIRO_EXITOSO' THEN w.amount END), 0.0),
            COALESCE(AVG(CASE WHEN w.status = 'RETIRO_EXITOSO' THEN w.amount END), 0.0),
            COALESCE(MAX(CASE WHEN w.status = 'FONDOS_INSUFICIENTES' THEN w.amount END), 0.0),
            COALESCE(SUM(CASE WHEN w.status = 'RETIRO_EXITOSO' THEN w.amount END), 0.0),
            COALESCE(SUM(CASE WHEN w.status = 'FONDOS_INSUFICIENTES' THEN w.amount END), 0.0),
            COALESCE(AVG(CASE WHEN w.status = 'FONDOS_INSUFICIENTES' THEN w.amount END), 0.0),
            COALESCE(SUM(w.amount), 0.0),
            DATE_FORMAT(MAX(CASE WHEN w.status = 'RETIRO_EXITOSO' THEN w.date END), '%Y-%m-%d %H:%i:%s')
        FROM withdrawal_attempts w
        INNER JOIN users u ON w.user_id = u.id
        GROUP BY u.id, u.name
        """, nativeQuery = true)
    List<Object[]> getWithdrawalReport();
}