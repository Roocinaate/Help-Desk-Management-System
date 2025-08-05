/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package help.desk.system;


import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.sql.*;
import java.awt.event.*;

public class ForgotPassword extends JFrame implements ActionListener{

    private JPanel contentPane;
    private JTextField tfusername,tfemail,tfpass,tfsecurity,tfans;
    private JButton b1,b2,b3;

    public static void main(String[] args) {
	new ForgotPassword().setVisible(true);
    }

    public ForgotPassword() {

        setBounds(500, 200, 850, 400);
	contentPane = new JPanel();
	contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	setContentPane(contentPane);
        contentPane.setBackground(Color.WHITE);
	contentPane.setLayout(null);

	JLabel l1 = new JLabel("Username");
	l1.setFont(new Font("Tahoma", Font.BOLD, 13));
	l1.setBounds(109, 83, 87, 29);
	contentPane.add(l1);

	JLabel l2 = new JLabel("Email");
	l2.setFont(new Font("Tahoma", Font.BOLD, 13));
	l2.setBounds(109, 122, 75, 21);
	contentPane.add(l2);

	JLabel l3 = new JLabel("Your Security Question");
	l3.setFont(new Font("Tahoma", Font.BOLD, 13));
	l3.setBounds(109, 154, 156, 27);
	contentPane.add(l3);

	JLabel l4 = new JLabel("Answer");
	l4.setFont(new Font("Tahoma", Font.BOLD, 13));
	l4.setBounds(109, 192, 104, 21);
	contentPane.add(l4);

	JLabel l5 = new JLabel("Password");
	l5.setFont(new Font("Tahoma", Font.BOLD, 13));
	l5.setBounds(109, 224, 104, 21);
	contentPane.add(l5);

	tfusername = new JTextField();
	tfusername.setFont(new Font("Tahoma", Font.BOLD, 13));
	tfusername.setForeground(new Color(105, 105, 105));
	tfusername.setBounds(277, 88, 139, 20);
	contentPane.add(tfusername);
	tfusername.setColumns(10);

	tfemail = new JTextField();
	tfemail.setEditable(false);
	tfemail.setFont(new Font("Tahoma", Font.BOLD, 13));
	tfemail.setForeground(new Color(165, 42, 42));
	tfemail.setColumns(10);
	tfemail.setBounds(277, 123, 139, 20);
	contentPane.add(tfemail);

	tfpass = new JTextField();
	tfpass.setEditable(false);
	tfpass.setFont(new Font("Tahoma", Font.BOLD, 12));
	tfpass.setForeground(new Color(72, 61, 139));
	tfpass.setColumns(10);
	tfpass.setBounds(277, 161, 221, 20);
	contentPane.add(tfpass);

	tfsecurity = new JTextField();
	tfsecurity.setFont(new Font("Tahoma", Font.BOLD, 13));
	tfsecurity.setForeground(new Color(205, 92, 92));
	tfsecurity.setColumns(10);
	tfsecurity.setBounds(277, 193, 139, 20);
	contentPane.add(tfsecurity);

	tfans = new JTextField();
	tfans.setEditable(false);
	tfans.setFont(new Font("Tahoma", Font.BOLD, 13));
	tfans.setForeground(new Color(50, 205, 50));
	tfans.setColumns(10);
	tfans.setBounds(277, 225, 139, 20);
	contentPane.add(tfans);
        
        ImageIcon c1 = new ImageIcon(ClassLoader.getSystemResource("help/desk/icon/forgotpassword.jpg"));
        Image i1 = c1.getImage().getScaledInstance(200, 200,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        
        JLabel l6 = new JLabel(i2);
        l6.setBounds(560, 70, 200, 200);
        add(l6);

	b1 = new JButton("Search");
	b1.addActionListener(this);
	b1.setFont(new Font("Tahoma", Font.BOLD, 12));
	b1.setBounds(428, 83, 80, 29);
	b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        contentPane.add(b1);

	b2 = new JButton("Retrieve");
	b2.addActionListener(this);
	b2.setFont(new Font("Tahoma", Font.BOLD, 12));
	b2.setBounds(426, 188, 85, 29);
	b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
	contentPane.add(b2);

	b3 = new JButton("Back");
	b3.addActionListener(this);
	b3.setFont(new Font("Tahoma", Font.BOLD, 13));
	b3.setBounds(233, 270, 101, 29);
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
	contentPane.add(b3);

	JPanel panel = new JPanel();
	panel.setBounds(47, 45, 508, 281);
        panel.setBackground(Color.WHITE);
	contentPane.add(panel);
    }
    
    public void actionPerformed(ActionEvent ae){
        try{
            Conn con = new Conn();
            if(ae.getSource() == b1){
                String sql = "select * from account where username=?";

		PreparedStatement st = con.c.prepareStatement(sql);

		st.setString(1, tfusername.getText());
		ResultSet rs = st.executeQuery();

		while (rs.next()) {
                    tfemail.setText(rs.getString("email"));
                    tfpass.setText(rs.getString("security"));
		}

            }
            if(ae.getSource() == b2){
                String sql = "select * from account where answer=?";
		PreparedStatement st = con.c.prepareStatement(sql);

		st.setString(1, tfsecurity.getText());
		ResultSet rs = st.executeQuery();

		while (rs.next()) {
                    	tfans.setText(rs.getString("password"));
		}

            }
            if(ae.getSource() == b3){
                this.setVisible(false);
		new Login().setVisible(true);
			
            }
        }catch(Exception e){
            
        }
    }

}