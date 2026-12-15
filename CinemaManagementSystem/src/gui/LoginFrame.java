package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import model.*;
import service.LoginService;

public class LoginFrame extends JFrame {

    private JRadioButton radCustomer;
    private JRadioButton radEmployee;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;

    public LoginFrame() {

        super("Cinema Management System - Login");

        setSize(420, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("CINEMA MANAGEMENT SYSTEM", JLabel.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(lblTitle, BorderLayout.NORTH);

        radCustomer = new JRadioButton("Customer", true);
        radEmployee = new JRadioButton("Employee", false);

        ButtonGroup group = new ButtonGroup();
        group.add(radCustomer);
        group.add(radEmployee);

        JPanel rolePanel = new JPanel();
        rolePanel.add(new JLabel("Login as:"));
        rolePanel.add(radCustomer);
        rolePanel.add(radEmployee);

        txtEmail = new JTextField(20);
        txtPassword = new JPasswordField(20);

        JPanel emailPanel = new JPanel();
        emailPanel.add(new JLabel("Email:     "));
        emailPanel.add(txtEmail);

        JPanel passwordPanel = new JPanel();
        passwordPanel.add(new JLabel("Password:"));
        passwordPanel.add(txtPassword);

        JPanel formPanel = new JPanel(new GridLayout(3, 1));
        formPanel.add(rolePanel);
        formPanel.add(emailPanel);
        formPanel.add(passwordPanel);
        add(formPanel, BorderLayout.CENTER);

        btnLogin = new JButton("Login");
        btnExit = new JButton("Exit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnExit);
        add(buttonPanel, BorderLayout.SOUTH);

        LoginHandler handler = new LoginHandler();
        btnLogin.addActionListener(handler);
        btnExit.addActionListener(handler);
        txtPassword.addActionListener(handler);
        getRootPane().setDefaultButton(btnLogin);
    }

    private class LoginHandler implements ActionListener {

        public void actionPerformed(ActionEvent event) {

            Object source = event.getSource();

            if (source == btnExit) {
                System.exit(0);
            }
            else {
                login();
            }
        }
    }

    private void login() {

        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email and password.");
            return;
        }

        if (radCustomer.isSelected()) {

            Customer customer = LoginService.loginCustomer(email, password);

            if (customer == null) {
                JOptionPane.showMessageDialog(this, "Incorrect email or password.",
                        "Login failed", JOptionPane.ERROR_MESSAGE);
                return;
            }

            dispose();
            new CustomerFrame(customer).setVisible(true);
        }
        else {

            Employee employee = LoginService.loginEmployee(email, password);

            if (employee == null) {
                JOptionPane.showMessageDialog(this, "Incorrect email or password.",
                        "Login failed", JOptionPane.ERROR_MESSAGE);
                return;
            }

            dispose();

            if (employee instanceof Admin) {
                new AdminFrame(employee).setVisible(true);
            }
            else if (employee instanceof Manager) {
                new ManagerFrame(employee).setVisible(true);
            }
            else {
                new CashierFrame(employee).setVisible(true);
            }
        }
    }
}


