package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class CheckPackage extends JFrame {

    String username;

    String[] package1 = {"GOLD PACKAGE", "6 Days and 7 Nights", "Complete Airport Assistance", "City tour", "Daily Buffet", "Welcome Drink", "Island Cruise", "Free Gaming", "Book now", "Rs 32000/-", "package1.jpg"};
    String[] package2 = {"SILVER PACKAGE", "5 Days and 6 Nights", "Tollfree entrance", "Tollfree tickets", "City tour", "Daily Buffet", "Island Cruise", "Book-Gaming", "Book now", "Rs 24000/-", "package2.jpg"};
    String[] package3 = {"BRONZE PACKAGE", "4 Days and 5 Nights", "Return airfare", "No tollfree tickets available", "No tollfree entry available", "City tour", "Daily Buffet", "Book-gaming", "Book now", "Rs 12000/-", "package3.jpg"};

    CheckPackage() {
        this("");
    }

    CheckPackage(String username) {
        this.username = username;
        setBounds(250, 100, 900, 600);

        JTabbedPane tab = new JTabbedPane();
        JPanel p1 = createPackage(package1);
        tab.addTab("Package 1", null, p1);

        JPanel p2 = createPackage(package2);
        tab.addTab("Package 2", null, p2);

        JPanel p3 = createPackage(package3);
        tab.addTab("Package 3", null, p3);

        add(tab);

        setVisible(true);
    }

    public JPanel createPackage(String[] pack) {

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(Color.WHITE);

        JLabel l1 = new JLabel(pack[0]);
        l1.setBounds(50, 5, 300, 30);
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("Tahoma", Font.BOLD, 30));
        p1.add(l1);

        JLabel l2 = new JLabel(pack[1]);
        l2.setBounds(30, 60, 300, 30);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l2);

        JLabel l3 = new JLabel(pack[2]);
        l3.setBounds(30, 110, 300, 30);
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l3);

        JLabel l4 = new JLabel(pack[3]);
        l4.setBounds(30, 160, 300, 30);
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l4);

        JLabel l5 = new JLabel(pack[4]);
        l5.setBounds(30, 210, 300, 30);
        l5.setForeground(Color.BLACK);
        l5.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l5);

        JLabel l6 = new JLabel(pack[5]);
        l6.setBounds(30, 260, 300, 30);
        l6.setForeground(Color.BLACK);
        l6.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l6);

        JLabel l7 = new JLabel(pack[6]);
        l7.setBounds(30, 310, 300, 30);
        l7.setForeground(Color.BLACK);
        l7.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l7);

        JLabel l8 = new JLabel(pack[7]);
        l8.setBounds(30, 360, 300, 30);
        l8.setForeground(Color.BLACK);
        l8.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l8);

        JButton bookNow = new JButton(pack[8]);
        bookNow.setBounds(60, 430, 180, 40);
        bookNow.setBackground(Color.RED);
        bookNow.setForeground(Color.WHITE);
        bookNow.setFont(new Font("Tahoma", Font.BOLD, 20));
        bookNow.addActionListener(e -> {
            setVisible(false);
            new BookPackage(username);
        });
        p1.add(bookNow);

        JLabel l10 = new JLabel(pack[9]);
        l10.setBounds(500, 430, 300, 30);
        l10.setForeground(Color.BLACK);
        l10.setFont(new Font("Tahoma", Font.BOLD, 25));
        p1.add(l10);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/" + pack[10]));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l11 = new JLabel(i3);
        l11.setBounds(350, 20, 500, 300);
        p1.add(l11);

        return p1;
    }

    public static void main(String[] args) {
        new CheckPackage();
    }
}