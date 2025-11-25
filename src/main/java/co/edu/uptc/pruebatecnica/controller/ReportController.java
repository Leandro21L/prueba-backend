package co.edu.uptc.pruebatecnica.controller;

import co.edu.uptc.pruebatecnica.model.WithdrawalReport;
import co.edu.uptc.pruebatecnica.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/report")
    public ResponseEntity<List<WithdrawalReport>> getReport(){
        try {
            List<WithdrawalReport> report = reportService.getReport();
            return ResponseEntity.ok(report);
        } catch (Exception ex) {
            System.err.println("Error en endpoint /report: " + ex.getMessage());
            ex.printStackTrace();
            return ResponseEntity.ok(List.of());
        }
    }
}
