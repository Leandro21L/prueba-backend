package co.edu.uptc.pruebatecnica.service;

import co.edu.uptc.pruebatecnica.model.WithdrawalReport;
import co.edu.uptc.pruebatecnica.repository.WithdrawalAttemptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportService {

    @Autowired
    private WithdrawalAttemptRepository attemptRepository;

    public List<WithdrawalReport> getReport() {
        try {
            List<Object[]> results = attemptRepository.getWithdrawalReport();

            return results.stream().map(row -> {
                WithdrawalReport report = new WithdrawalReport();

                report.setUserName((String) row[0]);
                report.setTotalWithdrawals(convertToLong(row[1]));
                report.setMaxSuccessful(convertToDouble(row[2]));
                report.setAvgSuccessful(convertToDouble(row[3]));
                report.setMaxRejected(convertToDouble(row[4]));
                report.setTotalSuccessful(convertToDouble(row[5]));
                report.setTotalRejected(convertToDouble(row[6]));
                report.setAvgRejected(convertToDouble(row[7]));
                report.setTotalAll(convertToDouble(row[8]));
                report.setLastSuccessful((String) row[9]);

                return report;
            }).collect(Collectors.toList());

        } catch (Exception e) {
            System.err.println("Error al obtener reporte: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private Long convertToLong(Object value) {
        if (value == null) {
            return 0L;
        }
        if (value instanceof Long) {
            return (Long) value;
        }
        if (value instanceof BigInteger) {
            return ((BigInteger) value).longValue();
        }
        if (value instanceof Integer) {
            return ((Integer) value).longValue();
        }
        return 0L;
    }

    private Double convertToDouble(Object value) {
        if (value == null) {
            return 0.0;
        }
        if (value instanceof Double) {
            return (Double) value;
        }
        if (value instanceof BigDecimal) {
            return ((BigDecimal) value).doubleValue();
        }
        if (value instanceof Integer) {
            return ((Integer) value).doubleValue();
        }
        if (value instanceof Long) {
            return ((Long) value).doubleValue();
        }
        return 0.0;
    }
}
