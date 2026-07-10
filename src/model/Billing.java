package model;

public class Billing {

    private int invoiceNo;
    private String clientName;
    private double amount;
    private String paymentStatus;

    public Billing() {

    }

    public Billing(int invoiceNo, String clientName,
                   double amount, String paymentStatus) {

        this.invoiceNo = invoiceNo;
        this.clientName = clientName;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public int getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(int invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {

        return "Invoice : " + invoiceNo +
                " | Client : " + clientName +
                " | Amount : ₹" + amount +
                " | Status : " + paymentStatus;
    }

}