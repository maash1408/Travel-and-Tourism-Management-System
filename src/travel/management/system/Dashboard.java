package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {

    String username;
    JButton signup, addPersonalDetails, updatePersonalDetails, viewPersonalDetails,
            checkPackages, bookPackage, viewPackage, viewhotels, bookhotel,
            viewBookedHotel, payments, about, logout, exitBtn;

    private static boolean escListenerRegistered = false;

    Dashboard(String username) {
        this.username = username;
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        // Register global ESC key shortcut to close any open child window and return to Dashboard
        if (!escListenerRegistered) {
            KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e -> {
                if (e.getID() == KeyEvent.KEY_PRESSED && e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    Window activeWindow = KeyboardFocusManager.getCurrentKeyboardFocusManager().getActiveWindow();
                    if (activeWindow instanceof JFrame && !(activeWindow instanceof Dashboard) && !(activeWindow instanceof Login)) {
                        activeWindow.dispose();
                        return true;
                    }
                }
                return false;
            });
            escListenerRegistered = true;
        }

        // Top Header
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0, 0, 102));
        p1.setBounds(0, 0, 1600, 65);
        add(p1);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        Image i2 = i1.getImage().getScaledInstance(70, 70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel icon = new JLabel(i3);
        icon.setBounds(5, 0, 70, 70);
        p1.add(icon);

        JLabel heading = new JLabel("Dashboard");
        heading.setBounds(80, 10, 300, 40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Tahoma", Font.BOLD, 30));
        p1.add(heading);

        // Left Sidebar Menu
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(0, 0, 102));
        p2.setBounds(0, 65, 300, 900);
        add(p2);

        signup                = createMenuButton("Signup", 0, p2);
        addPersonalDetails    = createMenuButton("Add Personal Details", 48, p2);
        updatePersonalDetails = createMenuButton("Update Personal Details", 96, p2);
        viewPersonalDetails   = createMenuButton("View Personal Details", 144, p2);
        checkPackages         = createMenuButton("Check Packages", 192, p2);
        bookPackage           = createMenuButton("Book Package", 240, p2);
        viewPackage           = createMenuButton("View Package", 288, p2);
        viewhotels            = createMenuButton("View Hotels", 336, p2);
        bookhotel             = createMenuButton("Book Hotel", 384, p2);
        viewBookedHotel       = createMenuButton("View Booked Hotel", 432, p2);
        payments              = createMenuButton("Payments", 480, p2);
        about                 = createMenuButton("About", 528, p2);

        // Logout / Switch Account
        logout = createMenuButton("Logout / Switch Account", 576, p2);
        logout.setBackground(new Color(0, 76, 153));

        // Exit Application
        exitBtn = createMenuButton("Exit", 624, p2);
        exitBtn.setBackground(new Color(153, 0, 0));

        // Background Image
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i5 = i4.getImage().getScaledInstance(1650, 1000, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel image = new JLabel(i6);
        image.setBounds(0, 0, 1650, 1000);
        add(image);

        JLabel text = new JLabel("Travel and Tourism Management System");
        text.setBounds(400, 70, 1200, 70);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Raleway", Font.PLAIN, 55));
        image.add(text);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private JButton createMenuButton(String label, int y, JPanel parent) {
        JButton btn = new JButton(label);
        btn.setBounds(0, y, 300, 48);
        btn.setBackground(new Color(0, 0, 102));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Tahoma", Font.PLAIN, 19));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMargin(new Insets(0, 25, 0, 0));
        btn.addActionListener(this);
        parent.add(btn);
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == signup) {
            new Signup();
        } else if (ae.getSource() == addPersonalDetails) {
            new AddCustomer(username);
        } else if (ae.getSource() == updatePersonalDetails) {
            new UpdateCustomer(username);
        } else if (ae.getSource() == viewPersonalDetails) {
            new ViewCustomer(username);
        } else if (ae.getSource() == checkPackages) {
            new CheckPackage(username);
        } else if (ae.getSource() == bookPackage) {
            new BookPackage(username);
        } else if (ae.getSource() == viewPackage) {
            new ViewPackage(username);
        } else if (ae.getSource() == viewhotels) {
            new CheckHotels(username);
        } else if (ae.getSource() == bookhotel) {
            new BookHotel(username);
        } else if (ae.getSource() == viewBookedHotel) {
            new ViewBookedHotel(username);
        } else if (ae.getSource() == payments) {
            new Payment(username);
        } else if (ae.getSource() == about) {
            new About();
        } else if (ae.getSource() == logout) {
            int confirm = JOptionPane.showConfirmDialog(this, "Logout and switch to another account?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                setVisible(false);
                dispose();
                new Login();
            }
        } else if (ae.getSource() == exitBtn) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to close the application?", "Exit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new Dashboard("");
    }
}