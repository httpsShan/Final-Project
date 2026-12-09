package Functions;

public class HistoryRecord {
    private final String date;
    private final double grandTotal;
    private final String status;

    public HistoryRecord(String date, double grandTotal, String status) {
        this.date = date;
        this.grandTotal = grandTotal;
        this.status = status;
    }

    public String getDate()       { return date; }
    public double getGrandTotal() { return grandTotal; }
    public String getStatus()     { return status; }
}
