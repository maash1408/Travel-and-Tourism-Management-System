package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class About extends JFrame implements ActionListener{
    About(){
        setBounds(250,100,500,550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        
        JLabel l1=new JLabel("ABOUT");
        l1.setBounds(200,10,100,40);
        l1.setForeground(Color.red);
        l1.setFont(new Font("Tahoma",Font.PLAIN,20));
        add(l1);
        
        String s= "About us"+"A travel and tourism package system typically refers to a structured offering by travel agencies or companies that includes various services bundled together for customers. These packages can include transportation, accommodation, meals, guided tours, and sometimes additional activities or amenities. They are designed to offer convenience, value, and sometimes exclusive experiences to travelers who prefer pre-planned itineraries.\n" +
"\n" +
"Key features of travel and tourism package systems often include:\n" +
"\n" +
"1. **Customization**: Options for customers to choose packages based on destination, duration, budget, and specific preferences (e.g., adventure, luxury, family-friendly).\n" +
"\n" +
"2. **Inclusions**: Clear details about what the package covers (flights, hotels, transfers, meals, sightseeing, etc.) and any optional extras available.\n" +
"\n" +
"3. **Booking and Payment**: Online platforms or agents facilitating easy booking, secure payments, and sometimes installment plans.\n" +
"\n" +
"4. **Customer Support**: Access to customer service for inquiries, changes, or emergencies before, during, and after the trip.\n" +
"\n" +
"5. **Destination Information**: Providing information about the destination, local customs, visa requirements, and practical travel tips.\n" +
"\n" +
"6. **Reviews and Recommendations**: Feedback from previous travelers and recommendations to help customers make informed choices.\n" +
"\n" +
"These systems aim to simplify travel planning for customers while ensuring a seamless and enjoyable experience.";
        TextArea area=new TextArea(s,10,40,Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20,100,450,300);
        add(area);
        
        JButton back=new JButton("Back");
        back.setBounds(200,420,100,20);
        back.addActionListener(this);
        add(back);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
    }
    
    public static void main(String[] args){
        new About();
    }
}
