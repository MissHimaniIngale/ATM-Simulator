package bank.management.system;

import javax.swing.*;
import java.awt.*;
 
import java.awt.event.*;
  
public class SignupTwo extends JFrame implements ActionListener {
    
    
     
    JTextField  pan,aadhar; 
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    JComboBox religion, category, occupation, education, income;
    String formno;
    
    SignupTwo(String formno){
        this.formno = formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        
         
        JLabel additionaldetails = new JLabel("Page 2: Additional Details "  );
        additionaldetails.setFont(new Font("Railway", Font.BOLD, 22));
        additionaldetails.setBounds(290, 80, 400, 30);
        add(additionaldetails);
         
         JLabel name = new JLabel("Religion:");
        name.setFont(new Font("Railway",Font.BOLD, 20));
        name.setBounds(100, 140, 100, 30);
        add(name);
        
        String valReligion[] = {"Hindu", "Muslim", "Christian", "Other"};
        religion   = new JComboBox(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
       
        JLabel fname = new JLabel("Category: "  );
        fname.setFont(new Font("Railway",Font.BOLD, 22));
        fname.setBounds(100, 190, 200, 30);
        add(fname);
       
        String valCategory[] = {"General", "OBC", "SC", "Open"};
        category   = new JComboBox(valCategory);
        category.setBackground(Color.WHITE);
        category.setBounds(300, 190, 400, 30);
        add(category );
        
        JLabel nname = new JLabel("Income: "  ); 
        nname.setFont(new Font("Railway",Font.BOLD, 22));
        nname.setBounds(100, 240, 200, 30);
        add(nname);
        
        String valIncome[] = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000"};
        income   = new JComboBox(valIncome);
        income.setBackground(Color.WHITE);
        income.setBounds(300, 240, 400, 30);
        add(income);
        
        JLabel dob = new JLabel("Education"  );
        dob.setFont(new Font("Railway",Font.BOLD, 22));
        dob.setBounds(100, 290, 200, 30);
        add(dob);
         
        JLabel gender = new JLabel("Qualification: "  );
        gender.setFont(new Font("Railway",Font.BOLD, 22));
        gender.setBounds(100, 315, 200, 30);
        add(gender);
          
         String educationalValues[] = {"Non-Graduate", "Graduate", "Post-Graduate", "Docterate", "Other"};
        education  = new JComboBox(educationalValues);
        education.setBackground(Color.WHITE);
        education.setBounds(300, 315, 400, 30);
        add(education);
        
        JLabel email = new JLabel("Occupation:  "  );
        email.setFont(new Font("Railway",Font.BOLD, 22));
        email.setBounds(100, 360, 200, 30);
        add(email);
        
        String occupationValues[] = {"Salaried", "Self-Employed", "Business_Employed", "Student", "Retired", "other"};
        occupation  = new JComboBox(occupationValues);
        occupation.setBackground(Color.WHITE);
        occupation.setBounds(300, 360, 400, 30);
        add(occupation);
        
        JLabel maritial = new JLabel("PAN Number: "  );
        maritial.setFont(new Font("Railway",Font.BOLD, 22));
        maritial.setBounds(100, 400, 200, 30);
        add(maritial);
        
        pan = new JTextField();
        pan.setFont(new Font("Railway", Font.BOLD, 14));
        pan.setBounds(300, 400, 400, 30);
        add(pan);
        
        
        JLabel address = new JLabel("Aadhar Number: "  );
        address.setFont(new Font("Railway",Font.BOLD, 22));
        address.setBounds(100, 440, 200, 30);
        add(address);
        
        aadhar = new JTextField();
        aadhar.setFont(new Font("Railway", Font.BOLD, 14));
        aadhar.setBounds(300, 440, 400, 30);
        add(aadhar);
        
        
        JLabel city = new JLabel("Senior Citizen: "  );
        city.setFont(new Font("Railway",Font.BOLD, 22));
        city.setBounds(100, 490, 200, 30);
        add(city);
        
        syes = new JRadioButton("Yes");
        syes.setBounds(300, 500, 100, 30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setBounds(400, 500, 100, 30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup smaritalgroup = new ButtonGroup();
        smaritalgroup.add(syes);
        smaritalgroup.add(sno);
        
        
        JLabel state = new JLabel("Existing Account: "  );
        state.setFont(new Font("Railway",Font.BOLD, 22));
        state.setBounds(100, 540, 200, 30);
        add(state);
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 540, 100, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(400, 540, 100, 30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        ButtonGroup emaritalgroup = new ButtonGroup();
        emaritalgroup.add(eyes);
        emaritalgroup.add(eno);
        
        next = new JButton("NEXT");
        next.setBackground(Color.BLACK);
        next.setFont(new Font("Railway", Font.BOLD,14 ));
        next.setForeground(Color.WHITE);
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);
        
        
        
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(800, 750);
        setLocation(350, 10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        String sreligion =(String) religion.getSelectedItem();
        String scategory =(String) category.getSelectedItem();
        String sincome = (String)income.getSelectedItem();
        String seducation = (String)education.getSelectedItem();
        String soccupation = (String)occupation.getSelectedItem();
        
        String seniorcitizen = null;
        if(syes.isSelected()){
            seniorcitizen ="Yes";
        }else if (sno.isSelected()){
            seniorcitizen ="No";
        } 
        
         
        String existingaccount = null;
        if(eyes.isSelected()){
            existingaccount = "Yes";
            
        }else if(eno.isSelected()){
            existingaccount ="No"; 
                 
        }
        String span = pan.getText();
        String saadhar = aadhar.getText();
        
        
        
        try 
        {
             
            Conn c = new Conn();
            String query = "insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+existingaccount+"')";
            c.s.executeUpdate(query);
            
            //Signup3 Object
           setVisible(false);
                new SignupThree(formno).setVisible(true);
        }catch (Exception e){
            e.printStackTrace();
        }
        
        
        
    }
    public static void main(String args[]){
       new SignupTwo("").setVisible(true);
       
    }
    
}
