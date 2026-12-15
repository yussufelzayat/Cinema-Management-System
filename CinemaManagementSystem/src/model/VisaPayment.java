
package model;

public class VisaPayment extends Payment {

    private String cardLastFourDigits;

    public VisaPayment(int paymentID, double amount, String paymentDate,
                       String cardLastFourDigits) {

        super(paymentID, amount, paymentDate);
        this.cardLastFourDigits = cardLastFourDigits;
    }

    @Override
    public void pay() {
        System.out.println("Visa payment successful: " + getAmount());
        System.out.println("Card ending in: " + cardLastFourDigits);
    }

    public String getCardLastFourDigits() {
        return cardLastFourDigits;
    }
}
