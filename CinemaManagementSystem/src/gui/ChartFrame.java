package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import service.BookingManager;

public class ChartFrame extends JFrame {

    private StatsPanel panel;
    private JButton btnMovie;
    private JButton btnExperience;
    private JButton btnStatus;

    public ChartFrame() {

        super("Sales Statistics");

        setSize(850, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        panel = new StatsPanel();
        add(panel, BorderLayout.CENTER);

        btnMovie = new JButton("Revenue per Movie");
        btnExperience = new JButton("Revenue per Experience");
        btnStatus = new JButton("Bookings by Status");

        JPanel buttons = new JPanel();
        buttons.add(btnMovie);
        buttons.add(btnExperience);
        buttons.add(btnStatus);
        add(buttons, BorderLayout.NORTH);

        ChartHandler handler = new ChartHandler();
        btnMovie.addActionListener(handler);
        btnExperience.addActionListener(handler);
        btnStatus.addActionListener(handler);

        panel.setData("Revenue per Movie (EGP)", BookingManager.revenueByMovie());
    }

    private class ChartHandler implements ActionListener {

        public void actionPerformed(ActionEvent event) {

            Object source = event.getSource();

            if (source == btnMovie) {
                panel.setData("Revenue per Movie (EGP)", BookingManager.revenueByMovie());
            }
            else if (source == btnExperience) {
                panel.setData("Revenue per Experience (EGP)",
                    BookingManager.revenueByExperience());
            }
            else if (source == btnStatus) {
                panel.setData("Number of Bookings by Status",
                    BookingManager.bookingsByStatus());
            }
        }
    }
}
