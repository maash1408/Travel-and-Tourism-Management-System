package travel.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class Payment extends JFrame {

    Payment() {
        this("");
    }

    Payment(String username) {
        setBounds(250, 120, 900, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel title = new JLabel("PAYMENT DETAILS & HISTORY");
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(new Color(0, 0, 102));
        title.setBounds(30, 15, 400, 30);
        add(title);

        JLabel userLabel = new JLabel("User: " + (username.isEmpty() ? "All Users" : username));
        userLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
        userLabel.setBounds(30, 50, 300, 20);
        add(userLabel);

        // Table setup
        String[] columns = {"Type", "Booking Name", "Dates", "Persons", "Amount", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 0, 102));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 85, 825, 340);
        add(scrollPane);

        int totalPaid = 0;

        try {
            Conn c = new Conn();
            String whereClause = username.isEmpty() ? "" : " WHERE username = '" + username + "'";

            // 1. Load Package Payments
            ResultSet rsPkg = c.s.executeQuery("SELECT * FROM bookpackage" + whereClause);
            while (rsPkg.next()) {
                String start = rsPkg.getString("startdate");
                String end = rsPkg.getString("enddate");
                String dates = (start != null && end != null) ? (start + " to " + end) : "Not specified";
                String price = rsPkg.getString("price");

                model.addRow(new Object[]{
                    "Package",
                    rsPkg.getString("package"),
                    dates,
                    rsPkg.getString("persons"),
                    price != null ? price : "Rs 0",
                    "Paid"
                });
                totalPaid += parseAmount(price);
            }

            // 2. Load Hotel Payments
            ResultSet rsHotel = c.s.executeQuery("SELECT * FROM bookhotel" + whereClause);
            while (rsHotel.next()) {
                String checkin = rsHotel.getString("checkin");
                String checkout = rsHotel.getString("checkout");
                String dates = (checkin != null && checkout != null) ? (checkin + " to " + checkout) : "Not specified";
                String price = rsHotel.getString("price");

                model.addRow(new Object[]{
                    "Hotel",
                    rsHotel.getString("name"),
                    dates,
                    rsHotel.getString("persons"),
                    price != null ? price : "Rs 0",
                    "Paid"
                });
                totalPaid += parseAmount(price);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel totalLabel = new JLabel("Total Amount Paid: Rs " + totalPaid);
        totalLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        totalLabel.setForeground(new Color(0, 128, 0));
        totalLabel.setBounds(30, 445, 400, 30);
        add(totalLabel);

        JButton back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(735, 445, 120, 30);
        back.addActionListener(e -> setVisible(false));
        add(back);

        setVisible(true);
    }

    private int parseAmount(String priceStr) {
        if (priceStr == null) return 0;
        String digits = priceStr.replaceAll("[^0-9]", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }

    public static void main(String[] args) {
        new Payment("");
    }
}