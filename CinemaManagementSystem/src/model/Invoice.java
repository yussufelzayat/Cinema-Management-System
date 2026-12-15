
package model;
import java.io.Serializable;


public class Invoice implements Serializable{

    private int invoiceID;
    private double amount;
    private String paymentDate;

    public Invoice(int invoiceID, double amount, String paymentDate) {
        this.invoiceID = invoiceID;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public void generateInvoice() {
        System.out.println("Invoice ID: " + invoiceID);
        System.out.println("Amount: " + amount);
        System.out.println("Payment Date: " + paymentDate);
    }

    public int getInvoiceID() {
        return invoiceID;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }
}
