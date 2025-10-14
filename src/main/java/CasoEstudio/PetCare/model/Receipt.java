package CasoEstudio.PetCare.model;

public class Receipt {
    private String receiptId;
    private double total;
    private String type;
    private String contentSummary;

    public Receipt() {}

    public Receipt(String receiptId, double total, String type, String contentSummary) {
        this.receiptId = receiptId;
        this.total = total;
        this.type = type;
        this.contentSummary = contentSummary;
    }

    public String getReceiptId() { return receiptId; }
    public void setReceiptId(String receiptId) { this.receiptId = receiptId; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getContentSummary() { return contentSummary; }
    public void setContentSummary(String contentSummary) { this.contentSummary = contentSummary; }
}
