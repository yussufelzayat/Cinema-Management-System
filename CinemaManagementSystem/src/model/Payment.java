
package model;
import java.io.Serializable;


public abstract class Payment implements Payable, Serializable {

    private int paymentID;
    private double amount;
    private String paymentDate;

    public Payment(int paymentID, double amount, String paymentDate) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    @Override
    public abstract void pay();

    public int getPaymentID() {
        return paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }
}
