package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class CheckHotels extends JFrame {

    String username;
    int currentIndex = 0;

    String[] hotelNames = {
            "Hotel Marriot", "Hotel Madarin", "Hotel Seasons", "Hotel Blue", "Hotel Classio",
            "Hotel BayClub", "Hotel BreezeBlow", "Hotel Buzz", "Hotel Happiez", "Hotel MossView"
        };
    
    String[] hotelDetails = {
    		"Cost/Person: Rs 2800  |  AC: +Rs 1500  |  Food: +Rs 1200",
            "Cost/Person: Rs 5400  |  AC: +Rs 2750  |  Food: +Rs 2800",
            "Cost/Person: Rs 4800  |  AC: +Rs 1600  |  Food: +Rs 2500",
            "Cost/Person: Rs 3700  |  AC: +Rs 2150  |  Food: +Rs 1050",
            "Cost/Person: Rs 3100  |  AC: +Rs 2150  |  Food: +Rs 1200",
            "Cost/Person: Rs 4400  |  AC: +Rs 2050  |  Food: +Rs 1900",
            "Cost/Person: Rs 3300  |  AC: +Rs 1700  |  Food: +Rs 1100",
            "Cost/Person: Rs 4300  |  AC: +Rs 2100  |  Food: +Rs 1600",
            "Cost/Person: Rs 4800  |  AC: +Rs 2600  |  Food: +Rs 1900",
            "Cost/Person: Rs 4000  |  AC: +Rs 2250  |  Food: +Rs 1900"
            };

    ImageIcon[] images = new ImageIcon[10];
    JLabel imageLabel, nameLabel, detailsLabel, counterLabel;

    CheckHotels() {
        this("");
    }

    CheckHotels(String username) {
        this.username = username;
        setBounds(350, 120, 800, 620);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        for (int i = 0; i < 10; i++) {
            ImageIcon raw = new ImageIcon(ClassLoader.getSystemResource("icons/hotel" + (i + 1) + ".jpg"));
            Image scaled = raw.getImage().getScaledInstance(800, 460, Image.SCALE_DEFAULT);
            images[i] = new ImageIcon(scaled);
        }

        imageLabel = new JLabel();
        imageLabel.setBounds(0, 0, 800, 460);
        add(imageLabel);

        nameLabel = new JLabel();
        nameLabel.setBounds(20, 470, 500, 35);
        nameLabel.setFont(new Font("Tahoma", Font.BOLD, 26));
        nameLabel.setForeground(new Color(0, 0, 102));
        add(nameLabel);

        counterLabel = new JLabel();
        counterLabel.setBounds(680, 475, 100, 25);
        counterLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        counterLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        add(counterLabel);

        detailsLabel = new JLabel();
        detailsLabel.setBounds(20, 505, 760, 25);
        detailsLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(detailsLabel);

        JButton prevBtn = new JButton("Previous");
        prevBtn.setBounds(20, 540, 120, 30);
        prevBtn.setBackground(Color.BLACK);
        prevBtn.setForeground(Color.WHITE);
        prevBtn.addActionListener(e -> {
            currentIndex = (currentIndex - 1 + hotelNames.length) % hotelNames.length;
            updateHotel();
        });
        add(prevBtn);

        JButton nextBtn = new JButton("Next");
        nextBtn.setBounds(160, 540, 120, 30);
        nextBtn.setBackground(Color.BLACK);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.addActionListener(e -> {
            currentIndex = (currentIndex + 1) % hotelNames.length;
            updateHotel();
        });
        add(nextBtn);

        JButton bookBtn = new JButton("Book Hotel");
        bookBtn.setBounds(500, 540, 130, 30);
        bookBtn.setBackground(new Color(0, 102, 204));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.addActionListener(e -> {
            setVisible(false);
            new BookHotel(username, hotelNames[currentIndex]);
        });
        add(bookBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(650, 540, 120, 30);
        backBtn.setBackground(Color.GRAY);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(e -> setVisible(false));
        add(backBtn);

        updateHotel();
        setVisible(true);
    }

    private void updateHotel() {
        imageLabel.setIcon(images[currentIndex]);
        nameLabel.setText(hotelNames[currentIndex]);
        detailsLabel.setText(hotelDetails[currentIndex]);
        counterLabel.setText((currentIndex + 1) + " / " + hotelNames.length);
    }

    public static void main(String[] args) {
        new CheckHotels();
    }
}