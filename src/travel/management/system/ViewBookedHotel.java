package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ViewBookedHotel extends JFrame {

    List<String[]> bookings = new ArrayList<>();
    int currentIndex = 0;

    JLabel labelusername, labelhotel, labelpersons, labeldays, labeldates, labelac, labelfood, labelid, labelnumber, labelphone, labelprice, counterLabel, imageLabel;
    JButton prevBtn, nextBtn, backBtn;
    Map<String, String> hotelImages = new HashMap<>();

    ViewBookedHotel(String username) {
        setBounds(250, 100, 1020, 620);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        hotelImages.put("Hotel Marriot", "icons/hotel1.jpg");
        hotelImages.put("Hotel Madarin", "icons/hotel2.jpg");
        hotelImages.put("Hotel Seasons", "icons/hotel3.jpg");
        hotelImages.put("Hotel Blue", "icons/hotel4.jpg");
        hotelImages.put("Hotel Classio", "icons/hotel5.jpg");
        hotelImages.put("Hotel BayClub", "icons/hotel6.jpg");
        hotelImages.put("Hotel BreezeBlow", "icons/hotel7.jpg");
        hotelImages.put("Hotel Buzz", "icons/hotel8.jpg");
        hotelImages.put("Hotel Happiez", "icons/hotel9.jpg");
        hotelImages.put("Hotel MossView", "icons/hotel10.jpg");

        JLabel text = new JLabel("VIEW BOOKED HOTELS");
        text.setFont(new Font("Tahoma", Font.BOLD, 20));
        text.setBounds(40, 10, 300, 30);
        add(text);

        counterLabel = new JLabel("");
        counterLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        counterLabel.setForeground(new Color(0, 0, 102));
        counterLabel.setBounds(330, 15, 150, 25);
        add(counterLabel);

        labelusername = addRow("Username", 60);
        labelhotel    = addRow("Hotel Name", 100);
        labelpersons  = addRow("Total Persons", 140);
        labeldays     = addRow("Total Days", 180);
        labeldates    = addRow("Stay Dates", 220);
        labelac       = addRow("AC / Non-AC", 260);
        labelfood     = addRow("Food Included", 300);
        labelid       = addRow("Id", 340);
        labelnumber   = addRow("Number", 380);
        labelphone    = addRow("Phone", 420);
        labelprice    = addRow("Total Cost", 460);

        imageLabel = new JLabel();
        imageLabel.setBounds(480, 55, 500, 380);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(imageLabel);

        prevBtn = new JButton("Previous");
        prevBtn.setBackground(Color.BLACK);
        prevBtn.setForeground(Color.WHITE);
        prevBtn.setBounds(40, 520, 110, 30);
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
        nextBtn.setBounds(170, 520, 110, 30);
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
        backBtn.setBounds(300, 520, 110, 30);
        backBtn.addActionListener(e -> setVisible(false));
        add(backBtn);

        // Load all booked hotels for this user
        try {
            Conn conn = new Conn();
            String query = "select * from bookhotel where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            while (rs.next()) {
                String checkin = rs.getString("checkin");
                String checkout = rs.getString("checkout");
                String dates = (checkin != null && checkout != null) ? (checkin + " to " + checkout) : "Not specified";

                bookings.add(new String[] {
                    rs.getString("username"),
                    rs.getString("name"),
                    rs.getString("persons"),
                    rs.getString("days"),
                    dates,
                    rs.getString("ac"),
                    rs.getString("food"),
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
        val.setBounds(210, y, 260, 25);
        add(val);
        return val;
    }

    private void displayBooking() {
        String[] b = bookings.get(currentIndex);
        labelusername.setText(b[0]);
        labelhotel.setText(b[1]);
        labelpersons.setText(b[2]);
        labeldays.setText(b[3]);
        labeldates.setText(b[4]);
        labelac.setText(b[5]);
        labelfood.setText(b[6]);
        labelid.setText(b[7]);
        labelnumber.setText(b[8]);
        labelphone.setText(b[9]);
        labelprice.setText(b[10]);

        counterLabel.setText("Booking " + (currentIndex + 1) + " of " + bookings.size());

        String path = hotelImages.getOrDefault(b[1], "icons/hotel1.jpg");
        URL imgUrl = ClassLoader.getSystemResource(path);
        if (imgUrl != null) {
            ImageIcon raw = new ImageIcon(imgUrl);
            Image scaled = raw.getImage().getScaledInstance(500, 380, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("Image not found: " + path);
        }
    }

    public static void main(String[] args) {
        new ViewBookedHotel("");
    }
}