package service;

import java.util.*;
import model.*;
import app.Main;
import data.FileManager;

public class PromotionManager {

    public static void managePromotions(Scanner input) {

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n======= MANAGE PROMOTIONS =======");
            System.out.println("1. View Promotions");
            System.out.println("2. Add Promotion");
            System.out.println("3. Delete Promotion");
            System.out.println("4. Back");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                viewPromotions();
            }
            else if (choice == 2) {
                addPromotion(input);
            }
            else if (choice == 3) {
                deletePromotion(input);
            }
            else if (choice != 4) {
                System.out.println("Invalid choice.");
            }
        }
    }

    public static void viewPromotions() {

        System.out.println("\n======= PROMOTIONS =======");

        if (Main.promotions.isEmpty()) {
            System.out.println("No promotions available.");
            return;
        }

        for (Promotion promotion : Main.promotions) {

            System.out.println("Promotion ID: " + promotion.getPromotionID());
            System.out.println("Description: " + promotion.getDescription());
            System.out.println("Discount: " + promotion.getDiscountPercentage() + "%");
            System.out.println("Start Date: " + promotion.getStartDate());
            System.out.println("End Date: " + promotion.getEndDate());
            System.out.println("--------------------------");
        }
    }

    public static void addPromotion(Scanner input) {

        System.out.println("\n======= ADD PROMOTION =======");

        System.out.print("Enter promotion ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter description: ");
        String description = input.nextLine();

        System.out.print("Enter discount percentage: ");
        double discount = input.nextDouble();
        input.nextLine();

        System.out.print("Enter start date: ");
        String startDate = input.nextLine();

        System.out.print("Enter end date: ");
        String endDate = input.nextLine();

        Promotion promotion = new Promotion(
            id, description, discount, startDate, endDate
        );

        Main.promotions.add(promotion);
        FileManager.savePromotions();

        System.out.println("Promotion added successfully!");
    }

    public static void deletePromotion(Scanner input) {

        System.out.print("\nEnter promotion ID to delete: ");
        int id = input.nextInt();

        for (int i = 0; i < Main.promotions.size(); i++) {

            if (Main.promotions.get(i).getPromotionID() == id) {

                Main.promotions.remove(i);
                FileManager.savePromotions();

                System.out.println("Promotion deleted successfully!");
                return;
            }
        }

        System.out.println("Promotion not found.");
    }

    public static int nextPromotionID() {

        int max = 0;

        for (Promotion promotion : Main.promotions) {
            if (promotion.getPromotionID() > max) {
                max = promotion.getPromotionID();
            }
        }

        return max + 1;
    }

    public static Promotion addPromotion(String description, double discount,
            String startDate, String endDate) {

        Promotion promotion = new Promotion(
            nextPromotionID(), description, discount, startDate, endDate
        );

        Main.promotions.add(promotion);
        FileManager.savePromotions();

        return promotion;
    }

    public static boolean deletePromotion(int id) {

        for (int i = 0; i < Main.promotions.size(); i++) {

            if (Main.promotions.get(i).getPromotionID() == id) {

                Main.promotions.remove(i);
                FileManager.savePromotions();

                return true;
            }
        }

        return false;
    }

    public static String promotionLabel(Promotion promotion) {
        return promotion.getPromotionID() + " - " + promotion.getDescription()
             + " (" + promotion.getDiscountPercentage() + "%)";
    }

    public static String getPromotionsText() {

        if (Main.promotions.isEmpty()) {
            return "No promotions available.";
        }

        String text = "";

        for (Promotion promotion : Main.promotions) {
            text += "Promotion ID: " + promotion.getPromotionID() + "\n"
                  + "Description: " + promotion.getDescription() + "\n"
                  + "Discount: " + promotion.getDiscountPercentage() + "%\n"
                  + "Start Date: " + promotion.getStartDate() + "\n"
                  + "End Date: " + promotion.getEndDate() + "\n"
                  + "--------------------------\n";
        }

        return text;
    }
}
