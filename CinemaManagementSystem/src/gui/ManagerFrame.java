package gui;

import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;
import app.Main;
import model.*;
import network.CinemaClient;
import service.*;

public class ManagerFrame extends RoleFrame {

    private JButton btnViewEmployees;
    private JButton btnAddEmployee;
    private JButton btnDeleteEmployee;
    private JButton btnViewPromotions;
    private JButton btnAddPromotion;
    private JButton btnDeletePromotion;
    private JButton btnSales;
    private JButton btnChart;
    private JButton btnOnline;

    public ManagerFrame(Employee manager) {

        super("Manager Menu", manager);

        btnViewEmployees = addButton("View Employees");
        btnAddEmployee = addButton("Add Employee");
        btnDeleteEmployee = addButton("Delete Employee");
        btnViewPromotions = addButton("View Promotions");
        btnAddPromotion = addButton("Add Promotion");
        btnDeletePromotion = addButton("Delete Promotion");
        btnSales = addButton("Sales Report");
        btnChart = addButton("Statistics Chart");
        btnOnline = addButton("Online Sales (Network)");

        showText("Welcome! Choose an option from the left.");
    }

    protected void handle(Object source) {

        if (source == btnViewEmployees) {
            showText(EmployeeManager.getEmployeesText());
        }
        else if (source == btnAddEmployee) {
            addEmployee();
        }
        else if (source == btnDeleteEmployee) {
            deleteEmployee();
        }
        else if (source == btnViewPromotions) {
            showText(PromotionManager.getPromotionsText());
        }
        else if (source == btnAddPromotion) {
            addPromotion();
        }
        else if (source == btnDeletePromotion) {
            deletePromotion();
        }
        else if (source == btnSales) {
            showText(BookingManager.getSalesReportText());
        }
        else if (source == btnChart) {
            new ChartFrame().setVisible(true);
        }
        else if (source == btnOnline) {
            onlineSales();
        }
    }

    private void addEmployee() {

        JComboBox<String> cboType = new JComboBox<>(
            new String[]{"Admin", "Manager", "Cashier"});
        JTextField txtName = new JTextField(20);
        JTextField txtEmail = new JTextField(20);
        JTextField txtPassword = new JTextField(20);
        JTextField txtSalary = new JTextField(20);
        JTextField txtHireDate = new JTextField(Main.today(), 20);

        Object[] fields = {
            "Employee type:", cboType,
            "Name:", txtName,
            "Email:", txtEmail,
            "Password:", txtPassword,
            "Salary:", txtSalary,
            "Hire date (dd/MM/yyyy):", txtHireDate
        };

        while (askForm("Add Employee", fields)) {

            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText().trim();
            String hireDate = txtHireDate.getText().trim();
            double salary = toDouble(txtSalary.getText());

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                error("Name, email and password cannot be empty.");
                continue;
            }

            if (!email.contains("@")) {
                error("Email must contain @.");
                continue;
            }

            if (EmployeeManager.emailExists(email)) {
                error("An employee with this email already exists.");
                continue;
            }

            if (salary <= 0) {
                error("Salary must be a number greater than 0.");
                continue;
            }

            if (!hireDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
                error("Hire date must look like 01/01/2025.");
                continue;
            }

            EmployeeManager.addEmployee((String) cboType.getSelectedItem(),
                name, email, password, salary, hireDate);

            showText("Employee added successfully!\n\n" + EmployeeManager.getEmployeesText());
            return;
        }
    }

    private void deleteEmployee() {

        ArrayList<Employee> others = new ArrayList<>();

        for (Employee employee : Main.employees) {
            if (employee.getUserID() != user.getUserID()) {
                others.add(employee);
            }
        }

        String[] labels = new String[others.size()];

        for (int i = 0; i < others.size(); i++) {
            labels[i] = EmployeeManager.employeeLabel(others.get(i));
        }

        int index = chooseIndex("Delete Employee", "Choose the employee to delete:", labels);

        if (index < 0) {
            return;
        }

        Employee employee = others.get(index);

        if (!confirm("Delete " + employee.getName() + "?")) {
            return;
        }

        EmployeeManager.deleteEmployee(employee.getUserID());
        showText("Employee deleted successfully!\n\n" + EmployeeManager.getEmployeesText());
    }

    private void addPromotion() {

        JTextField txtDescription = new JTextField(20);
        JTextField txtDiscount = new JTextField(20);
        JTextField txtStart = new JTextField(Main.today(), 20);
        JTextField txtEnd = new JTextField(Main.today(), 20);

        Object[] fields = {
            "Description:", txtDescription,
            "Discount percentage (1-100):", txtDiscount,
            "Start date (dd/MM/yyyy):", txtStart,
            "End date (dd/MM/yyyy):", txtEnd
        };

        while (askForm("Add Promotion", fields)) {

            String description = txtDescription.getText().trim();
            String start = txtStart.getText().trim();
            String end = txtEnd.getText().trim();
            double discount = toDouble(txtDiscount.getText());

            if (description.isEmpty()) {
                error("Description cannot be empty.");
                continue;
            }

            if (discount <= 0 || discount > 100) {
                error("Discount must be a number between 1 and 100.");
                continue;
            }

            if (!start.matches("\\d{2}/\\d{2}/\\d{4}")
                    || !end.matches("\\d{2}/\\d{2}/\\d{4}")) {
                error("Dates must look like 01/01/2026.");
                continue;
            }

            PromotionManager.addPromotion(description, discount, start, end);
            showText("Promotion added successfully!\n\n"
                + PromotionManager.getPromotionsText());
            return;
        }
    }

    private void deletePromotion() {

        ArrayList<Promotion> promotions = new ArrayList<>(Main.promotions);
        String[] labels = new String[promotions.size()];

        for (int i = 0; i < promotions.size(); i++) {
            labels[i] = PromotionManager.promotionLabel(promotions.get(i));
        }

        int index = chooseIndex("Delete Promotion", "Choose the promotion to delete:",
            labels);

        if (index < 0) {
            return;
        }

        if (!confirm("Delete this promotion?")) {
            return;
        }

        PromotionManager.deletePromotion(promotions.get(index).getPromotionID());
        showText("Promotion deleted successfully!\n\n"
            + PromotionManager.getPromotionsText());
    }

    private void onlineSales() {

        try {
            showText("Sales report received from the cinema server:\n\n"
                + CinemaClient.send("SALES"));
        } catch (IOException e) {
            error("Cannot reach the cinema server.");
        }
    }
}
