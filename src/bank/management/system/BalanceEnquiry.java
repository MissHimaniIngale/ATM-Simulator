 package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
 
 
 
public class BalanceEnquiry extends JFrame implements ActionListener {
    
    JButton back;
    String pinnumber;
    
    BalanceEnquiry(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);
        
         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900 ,900 , Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        back = new JButton("BACK");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);
        
        Conn c = new Conn();
int balance = 0;
    try {
        ResultSet rs = c.s.executeQuery(
    "SELECT SUM(CASE WHEN type='Deposit' THEN amount ELSE -amount END) AS balance " +
    "FROM bank WHERE pin = '"+pinnumber+"'"
);

 
if(rs.next()){
    balance = rs.getInt("balance");
}

System.out.println("Current Balance: " + balance);


        if(balance < Integer.parseInt("amount")){
            JOptionPane.showMessageDialog(null, "Insufficient Balance");
            return;
        }

        Date date = new Date();

        String query = "insert into bank values('"+pinnumber+"','"+date+"','Withdrawl','"+"amount"+"')";
        c.s.executeUpdate(query);

        JOptionPane.showMessageDialog(null, "Rs "+"amount"+" Debited Successfully");

        setVisible(false);
        new Transactions(pinnumber).setVisible(true);

    } catch (Exception e){
        e.printStackTrace();
    }

    
    JLabel text = new JLabel ("Your Current balance is RS "+ balance);
    text.setForeground(Color.WHITE);
    text.setBounds(179,300,400,30);
    image.add(text);
    
        setSize(900 ,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
        
        
    }
    
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Transactions(pinnumber).setVisible(true);
    }
   
    
    
    
    
    public static void main(String args[]){
        new BalanceEnquiry("");
    }
            
            
            
            
            
            
    
}
