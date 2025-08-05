/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package help.desk.system;

import java.sql.*;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class AdmissionCommittee extends JFrame{
    public static void main(String[] args) {
      new AdmissionCommittee().setVisible(true);
    }

    AdmissionCommittee() {    
      setBounds(550, 220, 900, 600);  
      setVisible(true);
      String[] Committe = new String[]{"p2.png","Admission Committee","Sri. Kiran K. N"+"-Assistant Professor – ECE", "Ms. Kruthi Jayaram"+"-Assistant Professor – EEE", "Sri. Santhosh K V"+"-Assistant Professor – MBA", "Smt. Shwethashree B-Assistant Professor – ME", "Dr. Karthik S-Associate Professor – CSE", "Smt. Abhilasha P. Kumar-Assistant Professor – AIML", "Smt. Kavya N.L.-Assistant Professor – ISE","","",""};
      String[] Progr = new String[]{"pro1.jpg","Program and Fee Deatils","Artificial Intelligence and Machine Learning-6.00lacs", "Computer Science and Engineering-8.00lacs", "Electronics and Communication Engineering-4.00lacs", "Information Science and Engineering-7.00lacs", "Electrical and Electronics Engineering-2.50lacs", "Mechanical Engineering-2.00lacs", "", "", "", ""};
      String[] Special = new String[]{"spec2.jpeg","Special fee Structure","Application fees-1000", "Registration and prospectus fees-1500", "College ID card & Library card fees-500", "Library fee-2000", "Bag & stationary kit-2000", "Student welfare and Insurance-1000", "Tab Based Internal Examination and result processing-1500", "", "", ""};
      
      JTabbedPane tabbedPane = new JTabbedPane();
      JPanel p1 = Adinfo(Committe);
      tabbedPane.addTab("Admission Committee", null, p1);
      
      JPanel p2 = Adinfo(Progr);
      tabbedPane.addTab("Program and Fee Deatils", null, p2);
      
      JPanel p3 = Adinfo(Special);
      tabbedPane.addTab("*Special fee Structure", null, p3);
      
      add(tabbedPane, BorderLayout.CENTER);    
   }
    
    public JPanel Adinfo(String[] pack){
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(Color.WHITE);
      
        ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("help/desk/icon/"+pack[0]));
        Image i3 = i1.getImage().getScaledInstance(550, 300,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i3);
        JLabel l1 = new JLabel(i2);
        l1.setBounds(400,0,450,420);
        p1.add(l1);

        JLabel lblName = new JLabel(pack[1]);
        lblName.setFont(new Font("Yu Mincho", Font.PLAIN, 30));
        lblName.setBounds(50, 5, 350, 53);
        p1.add(lblName);

        JLabel l3 = new JLabel(pack[2]);
        l3.setForeground(Color.RED);
        l3.setBounds(35, 70, 200, 14);
        p1.add(l3);

        JLabel lblId = new JLabel(pack[3]);
        lblId.setForeground(Color.BLUE);
        lblId.setBounds(35, 110, 200, 14);
        p1.add(lblId);

        JLabel l2 = new JLabel(pack[4]);
        l2.setForeground(Color.RED);
        l2.setBounds(35, 150, 200, 14);
        p1.add(l2);

        JLabel lblName_1 = new JLabel(pack[5]);
        lblName_1.setForeground(Color.BLUE);
        lblName_1.setBounds(35, 190, 200, 14);
        p1.add(lblName_1);

        JLabel lbl1 = new JLabel(pack[6]);
        lbl1.setForeground(Color.RED);
        lbl1.setBounds(35, 230, 200, 14);
        p1.add(lbl1);

        JLabel lbl2 = new JLabel(pack[7]);
        lbl2.setForeground(Color.BLUE);
        lbl2.setBounds(35, 270, 200, 14);
        p1.add(lbl2);

        JLabel lbl3 = new JLabel(pack[8]);
        lbl3.setForeground(Color.RED);
        lbl3.setBounds(35, 310, 200, 14);
        p1.add(lbl3);

        JLabel lbl4 = new JLabel(pack[9]);
        lbl4.setForeground(Color.BLUE);
        lbl4.setFont(new Font("Yu Mincho", Font.PLAIN, 20));
        lbl4.setBounds(35, 400, 200, 30);
        p1.add(lbl4);

        JLabel lbl5 = new JLabel(pack[10]);
        lbl5.setFont(new Font("Yu Mincho", Font.PLAIN, 30));
        lbl5.setBounds(35, 460, 400, 40);
        p1.add(lbl5);
        
        JLabel la1 = new JLabel(pack[11]);
        la1.setForeground(Color.RED);
        la1.setFont(new Font("Yu Mincho", Font.PLAIN, 30));
        la1.setBounds(600, 460, 400, 40);
        p1.add(la1);
        
        return p1;
    }
}
