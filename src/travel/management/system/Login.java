package travel.management.system;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton login, signup, password;
    JTextField tfusername;
    JPasswordField tfpassword;

    Login() {
        setSize(900, 420);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Left Panel: Custom Gradient Branding Showcase
        JPanel p1 = new JPanel() {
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
        p1.setBounds(0, 0, 420, 420);
        p1.setLayout(null);
        add(p1);

        JLabel badge = new JLabel("EXPLORE THE WORLD");
        badge.setBounds(35, 75, 350, 25);
        badge.setFont(new Font("SansSerif", Font.BOLD, 13));
        badge.setForeground(new Color(255, 215, 0)); // Gold accent
        p1.add(badge);

        JLabel title1 = new JLabel("TRAVEL & TOURISM");
        title1.setBounds(35, 110, 360, 40);
        title1.setFont(new Font("Georgia", Font.BOLD, 28));
        title1.setForeground(Color.WHITE);
        p1.add(title1);

        JLabel title2 = new JLabel("MANAGEMENT SYSTEM");
        title2.setBounds(35, 152, 360, 35);
        title2.setFont(new Font("SansSerif", Font.BOLD, 22));
        title2.setForeground(new Color(173, 216, 230));
        p1.add(title2);

        JSeparator divider = new JSeparator();
        divider.setBounds(35, 205, 120, 3);
        divider.setForeground(new Color(255, 215, 0));
        divider.setBackground(new Color(255, 215, 0));
        p1.add(divider);

        JLabel tagline = new JLabel("<html>Plan seamless trips, discover curated<br>packages, and book top-rated hotels<br>all in one place.</html>");
        tagline.setBounds(35, 225, 340, 80);
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tagline.setForeground(new Color(230, 240, 255));
        p1.add(tagline);

        // Right Panel: Login Form
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(Color.WHITE);
        p2.setBounds(420, 0, 480, 420);
        add(p2);

        JLabel welcome = new JLabel("Welcome Back");
        welcome.setBounds(60, 30, 300, 35);
        welcome.setFont(new Font("Tahoma", Font.BOLD, 24));
        welcome.setForeground(new Color(0, 32, 96));
        p2.add(welcome);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(60, 85, 100, 25);
        lblusername.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        p2.add(lblusername);

        tfusername = new JTextField();
        tfusername.setBounds(60, 115, 320, 32);
        tfusername.setBorder(new LineBorder(new Color(180, 180, 180)));
        tfusername.setFont(new Font("Tahoma", Font.PLAIN, 15));
        p2.add(tfusername);

        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(60, 165, 100, 25);
        lblpassword.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        p2.add(lblpassword);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(60, 195, 320, 32);
        tfpassword.setBorder(new LineBorder(new Color(180, 180, 180)));
        tfpassword.setFont(new Font("Tahoma", Font.PLAIN, 15));
        p2.add(tfpassword);

        login = new JButton("Login");
        login.setBounds(60, 255, 150, 34);
        login.setBackground(new Color(0, 51, 128));
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Tahoma", Font.BOLD, 14));
        login.setBorder(BorderFactory.createEmptyBorder());
        login.addActionListener(this);
        p2.add(login);

        signup = new JButton("Signup");
        signup.setBounds(230, 255, 150, 34);
        signup.setBackground(new Color(0, 128, 128));
        signup.setForeground(Color.WHITE);
        signup.setFont(new Font("Tahoma", Font.BOLD, 14));
        signup.setBorder(BorderFactory.createEmptyBorder());
        signup.addActionListener(this);
        p2.add(signup);

        password = new JButton("Forgot Password?");
        password.setBounds(130, 310, 180, 30);
        password.setBackground(Color.WHITE);
        password.setForeground(new Color(0, 51, 128));
        password.setFont(new Font("Tahoma", Font.BOLD, 13));
        password.setBorder(new LineBorder(new Color(0, 51, 128)));
        password.addActionListener(this);
        p2.add(password);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            try {
                String username = tfusername.getText();
                String pass = new String(tfpassword.getPassword());

                String query = "select * from account where username = '" + username + "' AND password = '" + pass + "'";
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                if (rs.next()) {
                    setVisible(false);
                    dispose();
                    new Loading(username);
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect username or password");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == signup) {
            setVisible(false);
            new Signup();
        } else {
            setVisible(false);
            new ForgetPassword();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}