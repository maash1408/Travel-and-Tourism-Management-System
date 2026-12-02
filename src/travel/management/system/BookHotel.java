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
import java.util.concurrent.TimeUnit;

public class BookHotel extends JFrame implements ActionListener {

    Choice chotel, cac, cfood;
    JTextField tfpersons;
    JSpinner spCheckIn, spCheckOut;
    String username;
    JLabel labelusername, labelid, labelnumber, labelphone, labelprice, labeldays, imageLabel;
    JButton checkprice, bookhotel, back;
    Map<String, String> hotelImages = new HashMap<>();

    BookHotel(String username) {
        this(username, null);
    }

    BookHotel(String username, String selectedHotel) {
        this.username = username;
        setBounds(200, 80, 1100, 660);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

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

        JLabel text = new JLabel("BOOK HOTEL");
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

        JLabel lblhotel = new JLabel("Select Hotel");
        lblhotel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblhotel.setBounds(40, 100, 150, 20);
        add(lblhotel);

        chotel = new Choice();
        chotel.setBounds(250, 100, 200, 20);
        add(chotel);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from hotel");
            while (rs.next()) {
                chotel.add(rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblpersons = new JLabel("Total Persons");
        lblpersons.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblpersons.setBounds(40, 140, 150, 25);
        add(lblpersons);

        tfpersons = new JTextField("1");
        tfpersons.setBounds(250, 140, 200, 25);
        add(tfpersons);

        // From Date (Check-in)
        JLabel lblcheckin = new JLabel("From Date");
        lblcheckin.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblcheckin.setBounds(40, 180, 150, 25);
        add(lblcheckin);

        Date today = new Date();
        spCheckIn = new JSpinner(new SpinnerDateModel(today, null, null, Calendar.DAY_OF_MONTH));
        spCheckIn.setEditor(new JSpinner.DateEditor(spCheckIn, "dd-MM-yyyy"));
        spCheckIn.setBounds(250, 180, 200, 25);
        add(spCheckIn);

        // To Date (Check-out) - defaults to tomorrow
        JLabel lblcheckout = new JLabel("To Date");
        lblcheckout.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblcheckout.setBounds(40, 220, 150, 25);
        add(lblcheckout);

        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        cal.add(Calendar.DAY_OF_MONTH, 1);
        Date tomorrow = cal.getTime();

        spCheckOut = new JSpinner(new SpinnerDateModel(tomorrow, null, null, Calendar.DAY_OF_MONTH));
        spCheckOut.setEditor(new JSpinner.DateEditor(spCheckOut, "dd-MM-yyyy"));
        spCheckOut.setBounds(250, 220, 200, 25);
        add(spCheckOut);

        // Auto-calculated Days
        JLabel lbldays = new JLabel("No. of Days");
        lbldays.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbldays.setBounds(40, 260, 150, 25);
        add(lbldays);

        labeldays = new JLabel("1");
        labeldays.setFont(new Font("Tahoma", Font.BOLD, 16));
        labeldays.setBounds(250, 260, 200, 25);
        add(labeldays);

        // Update days automatically whenever either date changes
        spCheckIn.addChangeListener(e -> updateDays());
        spCheckOut.addChangeListener(e -> updateDays());

        JLabel lblac = new JLabel("AC / Non-AC");
        lblac.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblac.setBounds(40, 300, 150, 25);
        add(lblac);

        cac = new Choice();
        cac.add("AC");
        cac.add("Non-AC");
        cac.setBounds(250, 300, 200, 20);
        add(cac);

        JLabel lblfood = new JLabel("Food Included");
        lblfood.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblfood.setBounds(40, 340, 150, 25);
        add(lblfood);

        cfood = new Choice();
        cfood.add("Yes");
        cfood.add("No");
        cfood.setBounds(250, 340, 200, 20);
        add(cfood);

        JLabel lblid = new JLabel("Id");
        lblid.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblid.setBounds(40, 380, 150, 20);
        add(lblid);

        labelid = new JLabel();
        labelid.setBounds(250, 380, 200, 25);
        add(labelid);

        JLabel lblnumber = new JLabel("Number");
        lblnumber.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblnumber.setBounds(40, 420, 150, 25);
        add(lblnumber);

        labelnumber = new JLabel();
        labelnumber.setBounds(250, 420, 200, 25);
        add(labelnumber);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblphone.setBounds(40, 460, 150, 20);
        add(lblphone);

        labelphone = new JLabel();
        labelphone.setBounds(250, 460, 200, 25);
        add(labelphone);

        JLabel lbltotal = new JLabel("Total Price");
        lbltotal.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbltotal.setBounds(40, 500, 150, 25);
        add(lbltotal);

        labelprice = new JLabel();
        labelprice.setFont(new Font("Tahoma", Font.BOLD, 16));
        labelprice.setBounds(250, 500, 200, 25);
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
        checkprice.setBounds(60, 550, 120, 30);
        checkprice.addActionListener(this);
        add(checkprice);

        bookhotel = new JButton("Book Hotel");
        bookhotel.setBackground(Color.BLACK);
        bookhotel.setForeground(Color.WHITE);
        bookhotel.setBounds(200, 550, 120, 30);
        bookhotel.addActionListener(this);
        add(bookhotel);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(340, 550, 120, 30);
        back.addActionListener(this);
        add(back);

        imageLabel = new JLabel();
        imageLabel.setBounds(520, 60, 520, 380);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(imageLabel);

        if (selectedHotel != null) {
            chotel.select(selectedHotel);
        }

        if (chotel.getItemCount() > 0) {
            updateHotelImage(chotel.getSelectedItem());
        }

        chotel.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                updateHotelImage(chotel.getSelectedItem());
            }
        });

        setVisible(true);
    }

    private long getCalculatedDays() {
        Date d1 = (Date) spCheckIn.getValue();
        Date d2 = (Date) spCheckOut.getValue();
        long diffInMillis = d2.getTime() - d1.getTime();
        return TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
    }

    private void updateDays() {
        long days = getCalculatedDays();
        if (days > 0) {
            labeldays.setText(String.valueOf(days));
        } else {
            labeldays.setText("Invalid (To Date must be after From Date)");
        }
    }

    private void updateHotelImage(String hotelName) {
        String path = hotelImages.getOrDefault(hotelName, "icons/hotel1.jpg");
        URL imgUrl = ClassLoader.getSystemResource(path);
        if (imgUrl != null) {
            ImageIcon raw = new ImageIcon(imgUrl);
            Image scaled = raw.getImage().getScaledInstance(520, 380, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("Image not found: " + path);
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == checkprice) {
            try {
                long days = getCalculatedDays();
                if (days <= 0) {
                    JOptionPane.showMessageDialog(this, "To Date must be after From Date.");
                    return;
                }
                int persons = Integer.parseInt(tfpersons.getText());
                if (persons <= 0) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number of persons.");
                    return;
                }

                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from hotel where name='" + chotel.getSelectedItem() + "'");
                while (rs.next()) {
                    int cost = Integer.parseInt(rs.getString("costperperson"));
                    int food = Integer.parseInt(rs.getString("foodincluded"));
                    int ac = Integer.parseInt(rs.getString("acroom"));

                    int total = cost;
                    total += cac.getSelectedItem().equals("AC") ? ac : 0;
                    total += cfood.getSelectedItem().equals("Yes") ? food : 0;
                    total = (int) (total * persons * days);
                    labelprice.setText("Rs " + total);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == bookhotel) {
            try {
                long days = getCalculatedDays();
                if (days <= 0) {
                    JOptionPane.showMessageDialog(this, "To Date must be after From Date.");
                    return;
                }
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                String fromDate = sdf.format((Date) spCheckIn.getValue());
                String toDate = sdf.format((Date) spCheckOut.getValue());

                Conn c = new Conn();
                String query = "insert into bookhotel (username, name, persons, days, ac, food, id, number, phone, price, checkin, checkout) values('"
                        + labelusername.getText() + "','" + chotel.getSelectedItem() + "','" + tfpersons.getText()
                        + "','" + days + "','" + cac.getSelectedItem() + "','" + cfood.getSelectedItem()
                        + "','" + labelid.getText() + "','" + labelnumber.getText() + "','" + labelphone.getText()
                        + "','" + labelprice.getText() + "','" + fromDate + "','" + toDate + "')";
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
        new BookHotel("");
    }
}