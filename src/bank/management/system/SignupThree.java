 package bank.management.system;

import javax.swing.*;
import java.awt.*;

import java.awt.event.*;
import java.util.*;
 
public class SignupThree extends JFrame implements ActionListener {
    
    
    JCheckBox c1, c2,c3,c4,c5,c6,c7;
     
    JButton submit, cancel;
    JRadioButton r1, r2, r3, r4;
     
    String formno;
    
    SignupThree(String formno){
        this.formno = formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");
        
         
        JLabel accountdetails = new JLabel("Page 3: Account Details "  );
        accountdetails.setFont(new Font("Railway", Font.BOLD, 22));
        accountdetails.setBounds(280, 30, 400, 40);
        add(accountdetails);
         
         JLabel type = new JLabel("Account Type:");
        type.setFont(new Font("Railway",Font.BOLD, 20));
        type.setBounds(90, 100, 200, 30);
        add(type);
        
        r1 = new JRadioButton("Fixed Deposit Account");
        r1.setBounds(100, 150, 250, 20);
        r1.setFont(new Font("Railway",Font.BOLD, 16));
        r1.setBackground(Color.WHITE);
        add(r1);
        
        r2 = new JRadioButton("Current Account");
        r2.setBounds(350, 150, 250, 20);
        r2.setFont(new Font("Railway",Font.BOLD, 16));
        r2.setBackground(Color.WHITE);
        add(r2);
         
        r3 = new JRadioButton("Recurring Account");
        r3.setBounds(100, 200, 250, 20);
        r3.setFont(new Font("Railway",Font.BOLD, 16));
        r3.setBackground(Color.WHITE);
        add(r3);
        
        r4 = new JRadioButton("Saving Account");
        r4.setBounds(350,200, 250, 20);
        r4.setFont(new Font("Railway",Font.BOLD, 16));
        r4.setBackground(Color.WHITE);
        add(r4);
        
        ButtonGroup  groupaccount = new ButtonGroup();
        groupaccount.add(r1);
        groupaccount.add(r2);
        groupaccount.add(r3);
        groupaccount.add(r4);
        
        
        
       
        JLabel card = new JLabel(" Card Number: " );
        card.setFont(new Font("Railway",Font.BOLD, 22));
        card.setBounds(90, 250, 200, 30);
        add(card);
        
        
        
        JLabel cnumber = new JLabel("XXXX-XXXX-XXXX-4184"  ); 
        cnumber.setFont(new Font("Railway",Font.BOLD, 22));
        cnumber.setBounds(330, 250, 400, 30);
        add(cnumber);
        
        JLabel carddetails = new JLabel("Your 16 Digit Card Number "  ); 
       carddetails.setFont(new Font("Railway",Font.BOLD, 12));
       carddetails.setBounds(100, 280, 300, 15);
        add(carddetails);
        
        JLabel pin = new JLabel(" PIN Number: " );
        pin.setFont(new Font("Railway",Font.BOLD, 22));
        pin.setBounds(90, 300, 200, 30);
        add(pin);
        
        JLabel pnumber = new JLabel("XXXX "  ); 
        pnumber.setFont(new Font("Railway",Font.BOLD, 22));
        pnumber.setBounds(330,300, 200, 30);
        add(pnumber);
        
         JLabel pindetails = new JLabel("Your 4 Digit PIN "  ); 
       pindetails.setFont(new Font("Railway",Font.BOLD, 12));
       pindetails.setBounds(115, 330, 300, 15);
        add(pindetails);
        
         
        JLabel sevices = new JLabel("Services Required:"  );
        sevices.setFont(new Font("Railway",Font.BOLD, 22));
        sevices.setBounds(90, 360, 400, 30);
        add(sevices);
         
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.WHITE);
        c1.setBounds(100, 400, 200, 30);
        c1.setFont(new Font("Railway", Font.BOLD, 16));
        add(c1);
        
        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setBounds(350, 400, 200, 30);
        c2.setFont(new Font("Railway", Font.BOLD, 16));
        add(c2);
        
        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setBounds(100, 450, 200, 30);
        c3.setFont(new Font("Railway", Font.BOLD, 16));
        add(c3);
        
        c4 = new JCheckBox("Email & SMS Alerts");
        c4.setBackground(Color.WHITE);
        c4.setBounds(350, 450, 200, 30);
        c4.setFont(new Font("Railway", Font.BOLD, 16));
        add(c4);
        
        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setBounds(100, 500, 200, 30);
        c5.setFont(new Font("Railway", Font.BOLD, 16));
        add(c5);
        
        c6 = new JCheckBox("E-statement");
        c6.setBackground(Color.WHITE);
        c6.setBounds(350, 500, 200, 30);
        c6.setFont(new Font("Railway", Font.BOLD, 16));
        add(c6);
                
        c7 = new JCheckBox("I hereby declaring that the above entered details are correct to the best of  knowledge. ");
        c7.setBackground(Color.WHITE);
        c7.setBounds(90, 550, 600, 30);
        c7.setFont(new Font("Railway", Font.BOLD, 12));
        add(c7);
        
        
        submit = new JButton("Submit");
               
        submit.setBackground(Color.BLACK);
        submit.setFont(new Font("Railway", Font.BOLD,14 ));
       submit.setForeground(Color.WHITE);
        submit.setBounds(250, 600, 100, 30);
        submit.addActionListener(this);
        add(submit);
        
        
          cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setFont(new Font("Railway", Font.BOLD,14 ));
       cancel.setForeground(Color.WHITE);
        cancel.setBounds(420, 600, 100, 30);
        cancel.addActionListener(this);
        add(cancel);
        
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(750, 700);
        setLocation(350, 10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
         
    
        if(ae.getSource() == submit){
              String accountType = "";
              String facility = "";
              if(r1.isSelected()) accountType = "Fixed Deposit Account";
            else if (r2.isSelected()) accountType = "Current Account";
            else if (r3.isSelected()) accountType = "Recurring Account";
            else if (r4.isSelected()) accountType = "Saving Account";
             if (accountType.equals("")) {
                JOptionPane.showMessageDialog(null, "Please select an account type");
                return;
            }

            if (!c7.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please confirm the declaration");
                return;
            }
            if (c1.isSelected()) facility += "ATM Card, ";
            if (c2.isSelected()) facility += "Internet Banking, ";
            if (c3.isSelected()) facility += "Mobile Banking, ";
            if (c4.isSelected()) facility += "Email & SMS Alerts, ";
            if (c5.isSelected()) facility += "Cheque Book, ";
            if (c6.isSelected()) facility += "E-Statement, ";
            if (!c1.isSelected() && !c2.isSelected() && !c3.isSelected()
        && !c4.isSelected() && !c5.isSelected() && !c6.isSelected()) {

    JOptionPane.showMessageDialog(null, "Please select at least one service");
    return;
}

             Random random = new Random();
            String cardnumber = "504093600000" + (1000 + random.nextInt(9000));
            String pinNumber = String.valueOf(1000 + random.nextInt(9000));

            
        
        try {
                Conn c = new Conn();
                String query1 = "insert into signupthree values('"
                        + formno + "','"
                        + accountType + "','"
                        + cardnumber + "','"
                        + pinNumber + "','"
                        + facility + "')";
                String query2 = "insert into login values('"
                        + formno + "','"
                        + cardnumber + "','"
                        + pinNumber + "')";  
                          

                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                JOptionPane.showMessageDialog(null,
                        "Account Created Successfully\nCard No: " + cardnumber + "\nPIN: " + pinNumber);
                setVisible(false);
                new Deposit(pinNumber).setVisible(false);

            } catch (Exception e) {
                System.out.println(e);
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SignupThree("").setVisible(true);
    }
}
 



         
        
        
        
         
        
        
   

