package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ViewPackage extends JFrame {

    List<String[]> bookings = new ArrayList<>();
    int currentIndex = 0;

    JLabel labelusername, labelpackage, labelpersons, labeldates, labelid, labelnumber, labelphone, labelprice, counterLabel, imageLabel;
    JButton prevBtn, nextBtn, backBtn;
    Map<String, String> packageImages = new HashMap<>();

    ViewPackage(String username) {
        setBounds(250, 120, 980, 540);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        packageImages.put("Gold Package", "icons/package1.jpg");
        packageImages.put("Silver Package", "icons/package2.jpg");
        packageImages.put("Bronze Package", "icons/package3.jpg");

        JLabel text = new JLabel("VIEW BOOKED PACKAGES");
        text.setFont(new Font("Tahoma", Font.BOLD, 20));
        text.setBounds(40, 10, 300, 30);
        add(text);

        counterLabel = new JLabel("");
        counterLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        counterLabel.setForeground(new Color(0, 0, 102));
        counterLabel.setBounds(340, 15, 160, 25);
        add(counterLabel);

        labelusername = addRow("Username", 60);
        labelpackage  = addRow("Package", 105);
        labelpersons  = addRow("Total Persons", 150);
        labeldates    = addRow("Travel Dates", 195);
        labelid       = addRow("Id", 240);
        labelnumber   = addRow("Number", 285);
        labelphone    = addRow("Phone", 330);
        labelprice    = addRow("Total Price", 375);

        imageLabel = new JLabel();
        imageLabel.setBounds(480, 55, 460, 340);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(imageLabel);

        prevBtn = new JButton("Previous");
        prevBtn.setBackground(Color.BLACK);
        prevBtn.setForeground(Color.WHITE);
        prevBtn.setBounds(40, 440, 110, 30);
        prevBtn.addActionListener(e -> {
            if (!bookings.isEmpty()) {
                currentIndex = (currentIndex - 1 + bookings.size()) % bookings.size();
                displayBooking();
            }
        });
        add(prevBtn);

        nextBtn = new JButton("Next");
        nextBtn.setBackground(Color.BLACK);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setBounds(170, 440, 110, 30);
        nextBtn.addActionListener(e -> {
            if (!bookings.isEmpty()) {
                currentIndex = (currentIndex + 1) % bookings.size();
                displayBooking();
            }
        });
        add(nextBtn);

        backBtn = new JButton("Back");
        backBtn.setBackground(Color.GRAY);
        backBtn.setForeground(Color.WHITE);
        backBtn.setBounds(300, 440, 110, 30);
        backBtn.addActionListener(e -> setVisible(false));
        add(backBtn);

        try {
            Conn conn = new Conn();
            String query = "select * from bookpackage where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            while (rs.next()) {
                String start = rs.getString("startdate");
                String end = rs.getString("enddate");
                String dates = (start != null && end != null) ? (start + " to " + end) : "Not specified";

                bookings.add(new String[] {
                    rs.getString("username"),
                    rs.getString("package"),
                    rs.getString("persons"),
                    dates,
                    rs.getString("id"),
                    rs.getString("number"),
                    rs.getString("phone"),
                    rs.getString("price")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (bookings.isEmpty()) {
            counterLabel.setText("No bookings found");
            prevBtn.setEnabled(false);
            nextBtn.setEnabled(false);
        } else {
            displayBooking();
            if (bookings.size() == 1) {
                prevBtn.setEnabled(false);
                nextBtn.setEnabled(false);
            }
        }

        setVisible(true);
    }

    private JLabel addRow(String title, int y) {
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lbl.setBounds(40, y, 150, 25);
        add(lbl);

        JLabel val = new JLabel();
        val.setFont(new Font("Tahoma", Font.BOLD, 15));
        val.setBounds(200, y, 260, 25);
        add(val);
        return val;
    }

    private void displayBooking() {
        String[] b = bookings.get(currentIndex);
        labelusername.setText(b[0]);
        labelpackage.setText(b[1]);
        labelpersons.setText(b[2]);
        labeldates.setText(b[3]);
        labelid.setText(b[4]);
        labelnumber.setText(b[5]);
        labelphone.setText(b[6]);
        labelprice.setText(b[7]);

        counterLabel.setText("Booking " + (currentIndex + 1) + " of " + bookings.size());

        String path = packageImages.getOrDefault(b[1], "icons/package1.jpg");
        URL imgUrl = ClassLoader.getSystemResource(path);
        if (imgUrl != null) {
            ImageIcon raw = new ImageIcon(imgUrl);
            Image scaled = raw.getImage().getScaledInstance(460, 340, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("Image not found: " + path);
        }
    }

    public static void main(String[] args) {
        new ViewPackage("");
    }
}