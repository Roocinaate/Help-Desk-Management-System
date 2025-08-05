/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * Create Package and open the template in the editor.
 */
package help.desk.system;


import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.*;

/**
 *
 * @author Kamal and Mustakim
 */
class AdminLogin extends JFrame implements ActionListener{
 
    private Container c;
    private JLabel lbllogin,userlbl,lblemail,lblpass,phonelbl;
    private Font f;
    private JTextField tiduser,temail,tpass,tphone;
    private JButton back,forgot,login;
   //   private String UserName,Password,Status;
 
   
  
    AdminLogin() {
           initcomponents();
        
    }
    public void initcomponents()
    {
        c=this.getContentPane();
        c.setLayout(null);
        
    this.setTitle("Admin Login");
    this.setSize(400, 400);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    f=new Font("",Font.BOLD,20);
    lbllogin=new JLabel("Login");
    lbllogin.setBounds(150, 20, 200, 30);
    lbllogin.setFont(f);
    lbllogin.setForeground(Color.black);
    c.add(lbllogin);
    
    userlbl=new JLabel("Username");
    userlbl.setBounds(20, 70, 100, 30);
    c.add(userlbl);
    
    lblemail=new JLabel("Email");
    lblemail.setBounds(20, 120, 100, 30);
    c.add(lblemail);
    
    lblpass=new JLabel("Password");
    lblpass.setBounds(20, 170, 100, 30);
    c.add(lblpass);
    
    phonelbl=new JLabel("Phone no.");
    phonelbl.setBounds(20, 220, 100, 30);
    c.add(phonelbl);
    
    tiduser=new JTextField();
    tiduser.setBounds(120, 70, 100, 30);
    c.add(tiduser);
    
    temail=new JTextField();
    temail.setBounds(120, 120, 100, 30);
    c.add(temail);
    
   tpass=new JTextField();
    tpass.setBounds(120, 170, 100, 30);
    c.add(tpass); 
    
    tphone=new JTextField();
    tphone.setBounds(120, 220, 100, 30);
    c.add(tphone);
    
    back=new JButton("Main Menu");
    back.setBounds(20, 300, 100, 50);
    back.addActionListener(this);
    c.add(back);
    
    forgot=new JButton("Forgot Password");
    forgot.setBounds(200, 300, 150, 50);
    forgot.addActionListener(this);
    c.add(forgot);
    
    login=new JButton("Login");
    login.setBounds(230, 160, 120, 50);
    login.addActionListener(this);
    c.add(login);
    
    }
    @Override
    public void actionPerformed(ActionEvent e) {
       String clickbutton=e.getActionCommand();
       
       if(clickbutton.equals(forgot.getText()))
       {
       Login l=new Login();
       l.setVisible(true);
       this.setVisible(false);
       }
       else if(clickbutton.equals(back.getText()))
       {
        //AdminHome ad=new AdminHome();
        //ad.setVisible(true);
        this.setVisible(false);
       }
       else if(clickbutton.equals(login.getText()))
       {
       createDB();
       JOptionPane.showMessageDialog(null,"Succesfully Login");
       }
       else{}
    }
    
    public void createDB()
    {
    String query="INSERT INTO `admin` VALUES('"+tiduser.getText()+"','"+temail.getText()+"','"+tpass.getText()+"','"+tphone.getText()+"')";
    System.out.println(query);
    Connection con=null;
    Statement st=null;
    
    try{
    
        Class.forName("com.mysql.cj.jdbc.Driver");
        con=DriverManager.getConnection("jdbc:mysql://localhost:3306/kamal","root","Mysql1234@");
        System.out.println("Connection Established");
        st=con.createStatement();
        System.out.println("Statement Created");
        st.execute(query);
        
    }catch(Exception e)
    {
    System.out.println(e);
    }
    
    finally{
    try{
    if(con!=null)
    {
    con.close();
     System.out.println("Connection Closed");
    }
    
    if(st!=null)
    {
    st.close();
     System.out.println("Statement Closed");
    }
    
    }catch(Exception e)
    {
     System.out.println(e);
    }
    }
    }
    
    public static void main(String[] args){
        new AdminLogin().setVisible(true);
    }
    
}