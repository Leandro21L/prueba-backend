package co.edu.uptc.pruebatecnica.model;

public class WithdrawalReport {
    private String userName;
    private Long totalWithdrawals;
    private Double maxSuccessful;
    private Double avgSuccessful;
    private Double maxRejected;
    private Double totalSuccessful;
    private Double totalRejected;
    private Double avgRejected;
    private Double totalAll;
    private String lastSuccessful;

    public WithdrawalReport() {
    }

    public WithdrawalReport(String userName, Long totalWithdrawals,
                            Double maxSuccessful, Double avgSuccessful,
                            Double maxRejected, Double totalSuccessful,
                            Double totalRejected, Double avgRejected,
                            Double totalAll, String lastSuccessful) {
        this.userName = userName;
        this.totalWithdrawals = totalWithdrawals;
        this.maxSuccessful = maxSuccessful != null ? maxSuccessful : 0.0;
        this.avgSuccessful = avgSuccessful != null ? avgSuccessful : 0.0;
        this.maxRejected = maxRejected != null ? maxRejected : 0.0;
        this.totalSuccessful = totalSuccessful != null ? totalSuccessful : 0.0;
        this.totalRejected = totalRejected != null ? totalRejected : 0.0;
        this.avgRejected = avgRejected != null ? avgRejected : 0.0;
        this.totalAll = totalAll != null ? totalAll : 0.0;
        this.lastSuccessful = lastSuccessful;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Long getTotalWithdrawals() {
        return totalWithdrawals;
    }

    public void setTotalWithdrawals(Long totalWithdrawals) {
        this.totalWithdrawals = totalWithdrawals;
    }

    public Double getMaxSuccessful() {
        return maxSuccessful;
    }

    public void setMaxSuccessful(Double maxSuccessful) {
        this.maxSuccessful = maxSuccessful;
    }

    public Double getAvgSuccessful() {
        return avgSuccessful;
    }

    public void setAvgSuccessful(Double avgSuccessful) {
        this.avgSuccessful = avgSuccessful;
    }

    public Double getMaxRejected() {
        return maxRejected;
    }

    public void setMaxRejected(Double maxRejected) {
        this.maxRejected = maxRejected;
    }

    public Double getTotalSuccessful() {
        return totalSuccessful;
    }

    public void setTotalSuccessful(Double totalSuccessful) {
        this.totalSuccessful = totalSuccessful;
    }

    public Double getTotalRejected() {
        return totalRejected;
    }

    public void setTotalRejected(Double totalRejected) {
        this.totalRejected = totalRejected;
    }

    public Double getAvgRejected() {
        return avgRejected;
    }

    public void setAvgRejected(Double avgRejected) {
        this.avgRejected = avgRejected;
    }

    public Double getTotalAll() {
        return totalAll;
    }

    public void setTotalAll(Double totalAll) {
        this.totalAll = totalAll;
    }

    public String getLastSuccessful() {
        return lastSuccessful;
    }

    public void setLastSuccessful(String lastSuccessful) {
        this.lastSuccessful = lastSuccessful;
    }
}
