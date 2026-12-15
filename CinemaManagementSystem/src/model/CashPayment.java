
package model;

public class CashPayment extends Payment {

    private double cashReceived;

    public CashPayment(int paymentID, double amount, String paymentDate,
                       double cashReceived) {

        super(paymentID, amount, paymentDate);
        this.cashReceived = cashReceived;
    }

    @Override
    public void pay() {

        if (cashReceived >= getAmount()) {
            System.out.println("Cash payment successful.");
            System.out.println("Change: " + getChange());
        } else {
            System.out.println("Insufficient cash.");
        }
    }

    public double getCashReceived() {
        return cashReceived;
    }

    public double getChange() {
        return cashReceived - getAmount();
    }
}
