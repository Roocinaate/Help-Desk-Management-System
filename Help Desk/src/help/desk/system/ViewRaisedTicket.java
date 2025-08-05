package help.desk.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.*;
import java.awt.event.*;

import javax.swing.JFrame;

public class ViewRaisedTicket extends JFrame implements ActionListener{
    
    JButton back;
    
    ViewRaisedTicket(String username){
        setBounds(450, 180, 870, 625);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel lblusername  = new JLabel("Username : ");
        lblusername.setBounds(30, 50,150, 25);
        add(lblusername);
        
        JLabel userlbl  = new JLabel();
        userlbl.setBounds(150, 50,150, 25);
        add(userlbl);
        
        JLabel lblemail  = new JLabel("Email-Id    : ");
        lblemail.setBounds(30, 110,150, 25);
        add(lblemail);
        
        JLabel emaillbl  = new JLabel();
        emaillbl.setBounds(150, 110,150, 25);
        add(emaillbl);
        
        JLabel lbltitle  = new JLabel("Title         : ");
        lbltitle.setBounds(30, 170,150, 25);
        add(lbltitle);
        
        JLabel titlelbl  = new JLabel();
        titlelbl.setBounds(150, 170,150, 25);
        add(titlelbl);
        
        JLabel lblpri  = new JLabel("Priority     : ");
        lblpri.setBounds(30, 230,150, 25);
        add(lblpri);
        
        JLabel prilbl  = new JLabel();
        prilbl.setBounds(150, 230,150, 25);
        add(prilbl);
        
        JLabel lbltype  = new JLabel("Type        : ");
        lbltype.setBounds(30, 290,150, 25);
        add(lbltype);
        
        JLabel typelbl  = new JLabel();
        typelbl.setBounds(150, 290,150, 25);
        add(typelbl);
        
        JLabel Descr  = new JLabel("Description   : ");
        Descr.setBounds(500, 50,150, 25);
        add(Descr);
        
        JLabel Descrlbl  = new JLabel();
        Descrlbl.setBounds(620, 50,150, 25);
        add(Descrlbl);
        
        JLabel Cate  = new JLabel("Category      : ");
        Cate.setBounds(500, 110,150, 25);
        add(Cate);
        
        JLabel Catelbl  = new JLabel();
        Catelbl.setBounds(620, 110,150, 25);
        add(Catelbl);
        
        JLabel phone  = new JLabel("Phone no.    : ");
        phone.setBounds(500, 170,150, 25);
        add(phone);
        
        JLabel phonelbl  = new JLabel();
        phonelbl.setBounds(620, 170,150, 25);
        add(phonelbl);
        
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(350, 350, 100, 25);
        back.addActionListener(this);
        add(back);
        
        //Image
        
        try{
            Conn  conn = new Conn();
            String q1 = "Select * from tickets where username = '"+username+"'";
            ResultSet rs = conn.s.executeQuery(q1);
            while(rs.next()) {
                
                userlbl.setText(rs.getString("username"));
                emaillbl.setText(rs.getString("email"));
                titlelbl.setText(rs.getString("Title"));
                prilbl.setText(rs.getString("Priority"));
                typelbl.setText(rs.getString("Type"));
                Descrlbl.setText(rs.getString("Description"));
                Catelbl.setText(rs.getString("Category"));
                phonelbl.setText(rs.getString("Phone"));
                
                
            }
            
        }catch (Exception e) {
            
            
        }
        
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae) {
        
        setVisible(false);
    }
    
    	public static void main(String[] args) {
            new ViewRaisedTicket("kamal");
	}
}