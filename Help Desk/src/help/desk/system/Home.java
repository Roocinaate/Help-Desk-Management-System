/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package help.desk.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


public class Home extends JFrame{
    String username;
    public static void main(String[] args) {
        new Home("").setVisible(true);
    }
    
    public Home(String username) {
        super("Help Desk Management System");
	this.username = username;
        setForeground(Color.CYAN);
        setLayout(null); 

        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("help/desk/icon/home1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1950, 1000,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); 
	JLabel NewLabel = new JLabel(i3);
	NewLabel.setBounds(0, 0, 1950, 1000); 
        add(NewLabel);
        
        JLabel l1 = new JLabel("Help Desk Management System");
	l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma", Font.PLAIN, 55));
	l1.setBounds(500, 60, 1000, 100);
	NewLabel.add(l1);
		
		
        JMenuBar menuBar = new JMenuBar();
	setJMenuBar(menuBar);
		
        JMenu m1 = new JMenu("TICKET");
        m1.setForeground(Color.BLUE);
	menuBar.add(m1);
		
        JMenuItem mi1 = new JMenuItem("RAISE TICKET");
	m1.add(mi1);
        
        JMenuItem mi2 = new JMenuItem("UPDATE TICKET DETAIL");
	m1.add(mi2);
        
        JMenuItem mi3 = new JMenuItem("VIEW TICKET DETAILS");
	m1.add(mi3);
        
        JMenuItem mi4 = new JMenuItem("DELETE RAISED TICKET");
	m1.add(mi4);
        
        mi1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    new RaiseTicket(username).setVisible(true);
                }catch(Exception e ){}
            }
	});
        
        mi2.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    new UpdateTicket(username).setVisible(true);
                }catch(Exception e ){}
            }
	});
        
        mi3.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    new ViewRaisedTicket(username).setVisible(true);
                }catch(Exception e ){}
            }
	});
        
        mi4.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    new DeleteRaisedTicket().setVisible(true);
                }catch(Exception e ){}
            }
	});
        
        
		
	JMenu m2 = new JMenu("ADMISSION");  // packages
        m2.setForeground(Color.RED);
	menuBar.add(m2);
        
        JMenuItem mi6 = new JMenuItem("Admission Committee(2022-2023)");
	m2.add(mi6);
        
        JMenuItem mi7 = new JMenuItem("Admission");
	m2.add(mi7);
        
        JMenuItem mi5 = new JMenuItem("Eligibility/Selection Process");
	m2.add(mi5);
        
        
        mi6.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    new AdmissionCommittee().setVisible(true);
                }catch(Exception e ){}
            }
	});
        

        mi7.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    new Admission(username).setVisible(true);
                }catch(Exception e ){}
            }
	});
        

	mi5.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    new EligibilitySelectionProcess(username).setVisible(true);
                }catch(Exception e ){}
                
            }
	});
        
        
        JMenu m3 = new JMenu("COMMITTEES"); // Hotels
        m3.setForeground(Color.BLUE);
	menuBar.add(m3);
        
        JMenuItem mi8 = new JMenuItem("Grievance redressal");  //BOOK HOTELS
	m3.add(mi8);
        
        JMenuItem mi9 = new JMenuItem("Anti Ragging");   //VIEW HOTELS
	m3.add(mi9);
        
        JMenuItem mi10 = new JMenuItem("Internal Committee For the Students with Disabilities");  //VIEW BOOKED HOTEL
	m3.add(mi10);
        
       // mi8.addActionListener(new ActionListener(){
         //   public void actionPerformed(ActionEvent ae){
         //       new GrievanceRedressal(username).setVisible(true);
         //   }
	//});
        
        
        
	//mi9.addActionListener(new ActionListener(){
          //  public void actionPerformed(ActionEvent ae){
          //      try{
           //         new Anti ragging().setVisible(true);
          //     }catch(Exception e ){}
            //}
	//});
        
      //  mi10.addActionListener(new ActionListener(){
         //   public void actionPerformed(ActionEvent ae){
          //      try{
          //          new AntiRagging(username).setVisible(true);
           //     }catch(Exception e ){}
         //   }
	//});
        
        JMenu m4 = new JMenu("PLACEMENTS"); //destination
        m4.setForeground(Color.RED);
	menuBar.add(m4);
        
        JMenuItem mi11 = new JMenuItem("Placements");
	m4.add(mi11);
        
        mi11.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                new Placement().setVisible(true);
            }
	});
        
        
        JMenu m6 = new JMenu("UTILITY");
        m6.setForeground(Color.RED);
	menuBar.add(m6);
        
        JMenuItem mi13 = new JMenuItem("NOTEPAD");
	m6.add(mi13);
        
        JMenuItem mi14 = new JMenuItem("CALCULATOR");
	m6.add(mi14);
        
        mi13.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    Runtime.getRuntime().exec("notepad.exe");
                }catch(Exception e){ }
            }
	});
        
        
        mi14.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    Runtime.getRuntime().exec("calc.exe");
                }catch(Exception e){ }
            }
	});
        
        JMenu m7 = new JMenu("ABOUT");
        m7.setForeground(Color.BLUE);
	menuBar.add(m7);
        
        JMenuItem mi15 = new JMenuItem("ABOUT");
	m7.add(mi15);
        
        mi15.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
               new About().setVisible(true);
            }
	});
        
        
        
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
	setVisible(true);
        getContentPane().setBackground(Color.WHITE);
    }
}