package travel.management.system;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Loading extends JFrame implements Runnable {

    Thread t;
    JProgressBar bar;
    JLabel statusLabel;
    String username;

    Loading(String username) {
        this.username = username;
        setSize(680, 380);
        setLocationRelativeTo(null);
        setUndecorated(true); // Clean borderless loading screen

        // Gradient background matching Login.java
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(0, 32, 96),
                    getWidth(), getHeight(), new Color(0, 128, 128)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);
        panel.setBorder(new LineBorder(new Color(255, 215, 0), 2));
        add(panel);

        JLabel badge = new JLabel("WELCOME ABOARD", SwingConstants.CENTER);
        badge.setBounds(0, 45, 680, 25);
        badge.setFont(new Font("SansSerif", Font.BOLD, 13));
        badge.setForeground(new Color(255, 215, 0));
        panel.add(badge);

        JLabel title = new JLabel("Travel & Tourism Management System", SwingConstants.CENTER);
        title.setBounds(0, 75, 680, 45);
        title.setFont(new Font("Georgia", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        panel.add(title);

        JSeparator divider = new JSeparator();
        divider.setBounds(240, 130, 200, 2);
        divider.setForeground(new Color(255, 215, 0));
        divider.setBackground(new Color(255, 215, 0));
        panel.add(divider);

        // Styled Progress Bar
        bar = new JProgressBar();
        bar.setBounds(140, 175, 400, 30);
        bar.setStringPainted(true);
        bar.setFont(new Font("Tahoma", Font.BOLD, 14));
        bar.setForeground(new Color(0, 168, 150));
        bar.setBackground(Color.WHITE);
        bar.setBorder(new LineBorder(Color.WHITE, 1));
        panel.add(bar);

        // Dynamic loading text
        statusLabel = new JLabel("Initializing your workspace...", SwingConstants.CENTER);
        statusLabel.setBounds(0, 220, 680, 25);
        statusLabel.setFont(new Font("SansSerif", Font.ITALIC, 15));
        statusLabel.setForeground(new Color(220, 240, 255));
        panel.add(statusLabel);

        // Welcome message
        String displayUser = (username == null || username.isEmpty()) ? "Guest" : username;
        JLabel welcomeLabel = new JLabel("Welcome, " + displayUser, SwingConstants.CENTER);
        welcomeLabel.setBounds(0, 300, 680, 30);
        welcomeLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        welcomeLabel.setForeground(new Color(255, 215, 0));
        panel.add(welcomeLabel);

        t = new Thread(this);
        t.start();

        setVisible(true);
    }

    public void run() {
        try {
            for (int i = 1; i <= 100; i++) {
                int max = bar.getMaximum();
                int value = bar.getValue();

                if (value < max) {
                    bar.setValue(value + 1);
                }

                if (i == 25) {
                    statusLabel.setText("Loading curated travel packages...");
                } else if (i == 55) {
                    statusLabel.setText("Syncing hotel listings & bookings...");
                } else if (i == 85) {
                    statusLabel.setText("Opening your dashboard...");
                }

                Thread.sleep(25); // Smooth ~2.5 second load
            }
            setVisible(false);
            dispose();
            new Dashboard(username);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Loading("ranjit_1410");
    }
}