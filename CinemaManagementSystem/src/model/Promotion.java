
package model;
import java.io.Serializable;


public class Promotion implements Serializable{

    private int promotionID;
    private String description;
    private double discountPercentage;
    private String startDate;
    private String endDate;

    public Promotion(int promotionID, String description, double discountPercentage,
                     String startDate, String endDate) {

        this.promotionID = promotionID;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public double calculateDiscount() {
        return discountPercentage;
    }

    public int getPromotionID() {
        return promotionID;
    }

    public String getDescription() {
        return description;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }
}
