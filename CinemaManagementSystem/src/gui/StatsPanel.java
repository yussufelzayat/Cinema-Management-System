package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import javax.swing.*;

public class StatsPanel extends JPanel {

    private String title = "";
    private ArrayList<String> labels = new ArrayList<>();
    private ArrayList<Double> values = new ArrayList<>();
    private int left = 70;
    private int slot = 1;
    private Color[] colors = {
        new Color(66, 133, 244),
        new Color(219, 68, 55),
        new Color(244, 180, 0),
        new Color(15, 157, 88),
        new Color(171, 71, 188)
    };

    public StatsPanel() {
        setBackground(Color.WHITE);
        addMouseListener(new BarClickHandler());
    }

    public void setData(String title, LinkedHashMap<String, Double> data) {
        this.title = title;
        labels = new ArrayList<>(data.keySet());
        values = new ArrayList<>(data.values());
        repaint();
    }

    private String format(double value) {

        if (value == Math.floor(value)) {
            return String.valueOf((int) value);
        }

        return String.valueOf(value);
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();
        int top = 60;
        int bottom = 50;
        int right = 20;
        int baseY = height - bottom;
        int chartHeight = baseY - top;

        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.drawString(title, left, 30);

        g.setFont(new Font("SansSerif", Font.PLAIN, 12));

        if (labels.isEmpty()) {
            g.drawString("No data to display yet.", left, 100);
            return;
        }

        double max = 0;

        for (double value : values) {
            if (value > max) {
                max = value;
            }
        }

        if (max == 0) {
            max = 1;
        }

        for (int i = 0; i <= 4; i++) {

            int y = baseY - chartHeight * i / 4;

            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(left, y, width - right, y);

            g.setColor(Color.BLACK);
            g.drawString(format(max * i / 4), 5, y + 5);
        }

        g.drawLine(left, top, left, baseY);
        g.drawLine(left, baseY, width - right, baseY);

        slot = (width - left - right) / labels.size();

        if (slot < 1) {
            slot = 1;
        }

        int barWidth = slot * 2 / 3;

        if (barWidth < 4) {
            barWidth = 4;
        }

        int maxChars = Math.max(3, slot / 8);

        for (int i = 0; i < labels.size(); i++) {

            int barHeight = (int) (chartHeight * values.get(i) / max);
            int x = left + i * slot + (slot - barWidth) / 2;
            int y = baseY - barHeight;

            g.setColor(colors[i % colors.length]);
            g.fillRect(x, y, barWidth, barHeight);

            g.setColor(Color.BLACK);
            g.drawRect(x, y, barWidth, barHeight);
            g.drawString(format(values.get(i)), x, y - 5);

            String label = labels.get(i);

            if (label.length() > maxChars) {
                label = label.substring(0, maxChars);
            }

            g.drawString(label, x, baseY + 20);
        }
    }

    private class BarClickHandler extends MouseAdapter {

        public void mouseClicked(MouseEvent e) {

            if (e.getX() < left) {
                return;
            }

            int index = (e.getX() - left) / slot;

            if (index < labels.size()) {
                JOptionPane.showMessageDialog(StatsPanel.this,
                    labels.get(index) + ": " + format(values.get(index)));
            }
        }
    }
}