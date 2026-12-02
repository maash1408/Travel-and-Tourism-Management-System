package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class BookPackage extends JFrame implements ActionListener {

    Choice cpackage;
    JTextField tfpersons;
    JSpinner spStartDate, spEndDate;
    String username;
    JLabel labelusername, labelid, labelnumber, labelphone, labelprice, imageLabel;
    JButton checkprice, bookpackage, back;
    Map<String, String> packageImages = new HashMap<>();

    BookPackage(String username) {
        this.username = username;
        setBounds(200, 100, 1100, 580);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        packageImages.put("Gold Package", "icons/package1.jpg");
        packageImages.put("Silver Package", "icons/package2.jpg");
        packageImages.put("Bronze Package", "icons/package3.jpg");

        JLabel text = new JLabel("BOOK PACKAGE");
        text.setBounds(100, 10, 200, 30);
        text.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(text);

        JLabel lblusername = new JLabel("Username");
        lblusername.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblusername.setBounds(40, 60, 150, 20);
        add(lblusername);

        labelusername = new JLabel();
        labelusername.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelusername.setBounds(250, 60, 200, 20);
        add(labelusername);

        JLabel lblpackage = new JLabel("Select Package");
        lblpackage.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblpackage.setBounds(40, 100, 150, 20);
        add(lblpackage);

        cpackage = new Choice();
        cpackage.add("Gold Package");
        cpackage.add("Silver Package");
        cpackage.add("Bronze Package");
        cpackage.setBounds(250, 100, 200, 20);
        add(cpackage);

        JLabel lblpersons = new JLabel("Total Persons");
        lblpersons.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblpersons.setBounds(40, 140, 150, 25);
        add(lblpersons);

        tfpersons = new JTextField("1");
        tfpersons.setBounds(250, 140, 200, 25);
        add(tfpersons);

        // From Date
        JLabel lblstart = new JLabel("From Date");
        lblstart.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblstart.setBounds(40, 180, 150, 25);
        add(lblstart);

        Date today = new Date();
        spStartDate = new JSpinner(new SpinnerDateModel(today, null, null, Calendar.DAY_OF_MONTH));
        spStartDate.setEditor(new JSpinner.DateEditor(spStartDate, "dd-MM-yyyy"));
        spStartDate.setBounds(250, 180, 200, 25);
        add(spStartDate);

        // To Date (auto-calculated from package duration, still editable)
        JLabel lblend = new JLabel("To Date");
        lblend.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblend.setBounds(40, 220, 150, 25);
        add(lblend);

        spEndDate = new JSpinner(new SpinnerDateModel(today, null, null, Calendar.DAY_OF_MONTH));
        spEndDate.setEditor(new JSpinner.DateEditor(spEndDate, "dd-MM-yyyy"));
        spEndDate.setBounds(250, 220, 200, 25);
        add(spEndDate);

        JLabel lblid = new JLabel("Id");
        lblid.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblid.setBounds(40, 260, 150, 20);
        add(lblid);

        labelid = new JLabel();
        labelid.setBounds(250, 260, 200, 25);
        add(labelid);

        JLabel lblnumber = new JLabel("Number");
        lblnumber.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblnumber.setBounds(40, 300, 150, 25);
        add(lblnumber);

        labelnumber = new JLabel();
        labelnumber.setBounds(250, 300, 200, 25);
        add(labelnumber);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblphone.setBounds(40, 340, 150, 20);
        add(lblphone);

        labelphone = new JLabel();
        labelphone.setBounds(250, 340, 200, 25);
        add(labelphone);

        JLabel lbltotal = new JLabel("Total Price");
        lbltotal.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbltotal.setBounds(40, 380, 150, 25);
        add(lbltotal);

        labelprice = new JLabel();
        labelprice.setFont(new Font("Tahoma", Font.BOLD, 16));
        labelprice.setBounds(250, 380, 200, 25);
        add(labelprice);

        try {
            Conn conn = new Conn();
            String query = "select * from customer where username='" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            while (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        checkprice = new JButton("Check Price");
        checkprice.setBackground(Color.BLACK);
        checkprice.setForeground(Color.WHITE);
        checkprice.setBounds(60, 440, 120, 30);
        checkprice.addActionListener(this);
        add(checkprice);

        bookpackage = new JButton("Book Package");
        bookpackage.setBackground(Color.BLACK);
        bookpackage.setForeground(Color.WHITE);
        bookpackage.setBounds(200, 440, 130, 30);
        bookpackage.addActionListener(this);
        add(bookpackage);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(350, 440, 110, 30);
        back.addActionListener(this);
        add(back);

        // Dynamic package image preview
        imageLabel = new JLabel();
        imageLabel.setBounds(520, 60, 520, 360);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(imageLabel);

        // Auto-update To Date and image when package or From Date changes
        spStartDate.addChangeListener(e -> updateEndDate());
        cpackage.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                updateEndDate();
                updatePackageImage(cpackage.getSelectedItem());
            }
        });

        updateEndDate();
        updatePackageImage(cpackage.getSelectedItem());
        setVisible(true);
    }

    private void updateEndDate() {
        Date start = (Date) spStartDate.getValue();
        Calendar cal = Calendar.getInstance();
        cal.setTime(start);

        String pack = cpackage.getSelectedItem();
        if ("Gold Package".equals(pack)) {
            cal.add(Calendar.DAY_OF_MONTH, 7);
        } else if ("Silver Package".equals(pack)) {
            cal.add(Calendar.DAY_OF_MONTH, 6);
        } else {
            cal.add(Calendar.DAY_OF_MONTH, 5);
        }
        spEndDate.setValue(cal.getTime());
    }

    private void updatePackageImage(String packageName) {
        String path = packageImages.getOrDefault(packageName, "icons/package1.jpg");
        URL imgUrl = ClassLoader.getSystemResource(path);
        if (imgUrl != null) {
            ImageIcon raw = new ImageIcon(imgUrl);
            Image scaled = raw.getImage().getScaledInstance(520, 360, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("Image not found: " + path);
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == checkprice) {
            String pack = cpackage.getSelectedItem();
            int cost = 0;
            if (pack.equals("Gold Package")) {
                cost = 32000;
            } else if (pack.equals("Silver Package")) {
                cost = 24000;
            } else {
                cost = 12000;
            }

            try {
                int persons = Integer.parseInt(tfpersons.getText());
                if (persons <= 0) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number of persons.");
                    return;
                }
                cost *= persons;
                labelprice.setText("Rs " + cost);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number of persons.");
            }
        } else if (ae.getSource() == bookpackage) {
            Date start = (Date) spStartDate.getValue();
            Date end = (Date) spEndDate.getValue();
            if (!end.after(start)) {
                JOptionPane.showMessageDialog(this, "To Date must be after From Date.");
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            String startDate = sdf.format(start);
            String endDate = sdf.format(end);

            try {
                Conn c = new Conn();
                String query = "insert into bookpackage (username, package, persons, id, number, phone, price, startdate, enddate) values('"
                        + labelusername.getText() + "','" + cpackage.getSelectedItem() + "','" + tfpersons.getText()
                        + "','" + labelid.getText() + "','" + labelnumber.getText() + "','" + labelphone.getText()
                        + "','" + labelprice.getText() + "','" + startDate + "','" + endDate + "')";
                c.s.executeUpdate(query);
                new Payment();
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new BookPackage("");
    }
}