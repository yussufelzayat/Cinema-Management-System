package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import model.*;

public abstract class RoleFrame extends JFrame {

    protected User user;
    protected JTextArea output;
    private JPanel buttonPanel;
    private JButton btnLogout;

    public RoleFrame(String title, User user) {

        super(title);

        this.user = user;

        setSize(850, 560);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JLabel lblWelcome = new JLabel("  Welcome, " + user.getName()
                + " (" + user.getRole() + ")");
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 16));


        buttonPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        JPanel westPanel = new JPanel(new BorderLayout());
        westPanel.add(buttonPanel, BorderLayout.NORTH);
        add(westPanel, BorderLayout.WEST);

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(output), BorderLayout.CENTER);

        btnLogout = new JButton("Logout");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnLogout);
        add(bottomPanel, BorderLayout.SOUTH);

        btnLogout.addActionListener(new ButtonHandler());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                logout();
            }
        });

    }

    protected abstract void handle(Object source);

    protected JButton addButton(String text) {
        JButton button = new JButton(text);
        button.addActionListener(new ButtonHandler());
        buttonPanel.add(button);
        return button;
    }

    private class ButtonHandler implements ActionListener {

        public void actionPerformed(ActionEvent event) {

            Object source = event.getSource();

            if (source == btnLogout) {
                logout();
            }
            else {
                handle(source);
            }
        }
    }

    protected void logout() {
        dispose();
        new LoginFrame().setVisible(true);
    }

    protected void showText(String text) {
        output.setText(text);
        output.setCaretPosition(0);
    }

    protected void info(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    protected void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    protected boolean confirm(String message) {
        int answer = JOptionPane.showConfirmDialog(this, message, "Confirm",
                JOptionPane.YES_NO_OPTION);
        return answer == JOptionPane.YES_OPTION;
    }

    protected boolean askForm(String title, Object[] fields) {
        int answer = JOptionPane.showConfirmDialog(this, fields, title,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        return answer == JOptionPane.OK_OPTION;
    }

    protected int chooseIndex(String title, String message, String[] labels) {

        if (labels.length == 0) {
            info("Nothing available to choose from.");
            return -1;
        }

        Object selected = JOptionPane.showInputDialog(this, message, title,
                JOptionPane.QUESTION_MESSAGE, null, labels, labels[0]);

        for (int i = 0; i < labels.length; i++) {
            if (labels[i].equals(selected)) {
                return i;
            }
        }

        return -1;
    }

    protected int toInt(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    protected double toDouble(String text) {
        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    protected String[] movieLabels(ArrayList<Movie> movies) {

        String[] labels = new String[movies.size()];

        for (int i = 0; i < movies.size(); i++) {
            labels[i] = movies.get(i).getMovieID() + " - " + movies.get(i).getTitle();
        }

        return labels;
    }
}
