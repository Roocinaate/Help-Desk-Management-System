/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package help.desk.system;

import java.awt.BorderLayout;
import java.awt.*;
import java.awt.EventQueue;

import javax.swing.border.EmptyBorder;

import java.awt.Font;
import java.awt.Image;
import java.sql.*;	
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class RaiseTicket extends JFrame {
	Connection conn = null;
	PreparedStatement pst = null;
	private JPanel contentPane;
	private JTextField tfTitle,emailJF,tfdesc,t4,t5,phoneno,lbusername,t8;
        JComboBox comboBox;
        JRadioButton r1,r2;
        Choice c1;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RaiseTicket frame = new RaiseTicket("");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public RaiseTicket(String username) throws SQLException {
		System.out.println(username);
                setBounds(580, 220, 850, 550);
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);
                
                ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("help/desk/icon/vi1.png"));
                Image i3 = i1.getImage().getScaledInstance(450, 500,Image.SCALE_DEFAULT);
                ImageIcon i2 = new ImageIcon(i3);
                JLabel l1 = new JLabel(i2);
                l1.setBounds(450,40,450,420);
                add(l1);
		
		JLabel lblName = new JLabel("Raise your Ticket");
		lblName.setFont(new Font("Yu Mincho", Font.PLAIN, 20));
		lblName.setBounds(118, 11, 260, 53);
		contentPane.add(lblName);
                
                JLabel l3 = new JLabel("Username :");
		l3.setBounds(35, 70, 200, 14);
		contentPane.add(l3);
                
                lbusername = new JTextField();
		lbusername.setBounds(271, 70, 150, 20);
		contentPane.add(lbusername);
		lbusername.setColumns(10);
                
                JLabel lblName_1 = new JLabel("Email :");
                lblName_1.setBounds(35, 100, 200, 14);
                contentPane.add(lblName_1);

                emailJF = new JTextField();
                emailJF.setBounds(271, 100, 150, 20);
                contentPane.add(emailJF);
                emailJF.setColumns(10);
                
                JLabel l2 = new JLabel("Title :");
		l2.setBounds(35, 140, 200, 14);
		contentPane.add(l2);
                
                tfTitle = new JTextField();
		tfTitle.setBounds(271, 140, 150, 20);
		contentPane.add(tfTitle);
		tfTitle.setColumns(10);
		
		JLabel lblPri = new JLabel("Priority :");
		lblPri.setBounds(35, 180, 200, 14);
		contentPane.add(lblPri);
                
                comboBox = new JComboBox(new String[] {"High", "Medium", "Low"});
		comboBox.setBounds(271, 180, 150, 20);
		contentPane.add(comboBox);

                
		JLabel lblType = new JLabel("Type :");
		lblType.setBounds(35, 220, 200, 14);
		contentPane.add(lblType);
                
                r1 = new JRadioButton("Personal");
                r1.setFont(new Font("Raleway", Font.BOLD, 14));
                r1.setBackground(Color.WHITE);
                r1.setBounds(271, 220, 90, 14);
                add(r1);
                
                r2 = new JRadioButton("College");
                r2.setFont(new Font("Raleway", Font.BOLD, 14));
                r2.setBackground(Color.WHITE);
                r2.setBounds(360, 220, 100, 14);
		add(r2);
                
                ButtonGroup bg = new ButtonGroup();
                bg.add(r1);
                bg.add(r2);
                
		JLabel lblDesc = new JLabel("Description :");
		lblDesc.setBounds(35, 260, 200, 14);
		contentPane.add(lblDesc);
                
                tfdesc = new JTextField();
		tfdesc.setBounds(271, 260, 150, 33);
		contentPane.add(tfdesc);
		tfdesc.setColumns(10);
		
		JLabel lblCat = new JLabel("Category :");
                lblCat.setBounds(35, 300, 200, 14);
                contentPane.add(lblCat);
                
                comboBox = new JComboBox(new String[] {"Department", "Documentation", "Library", "Placement Related", "Hostel", "BNM Cafe"});
                comboBox.setBounds(271, 300, 150, 20);
                contentPane.add(comboBox);
           	
		JLabel lblCheckInStatus = new JLabel("Phone :");
		lblCheckInStatus.setBounds(35, 340, 200, 14);
		contentPane.add(lblCheckInStatus);
                
                phoneno = new JTextField();
		phoneno.setBounds(271, 340, 150, 20);
		contentPane.add(phoneno);
		phoneno.setColumns(10);
                
                try{
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("select * from account where username = '"+username+"'");
                    while(rs.next()){
                        lbusername.setText(rs.getString("username"));  
                        emailJF.setText(rs.getString("email"));
                    }
                }catch(Exception e){ }
		
		

		JButton btnNewButton = new JButton("Raise");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            Conn c = new Conn();
                            String radio = null;
                            
                            if(r1.isSelected()){ 
                                radio = "Personal";
                            }
                            else if(r2.isSelected()){ 
                                radio = "College";
                            }
                           
                          
                            try{
	    			String username = lbusername.getText(); //username
                                String lbemail =  emailJF.getText();
                                String title =  tfTitle.getText();
	    			String priority =  (String)comboBox.getSelectedItem();
                                String type =  radio;
	    			String description =  tfdesc.getText();
                                String s1 = (String)comboBox.getSelectedItem();
                                String phone =  phoneno.getText();
                                
                                String q1 = "insert into tickets values('"+username+"','"+lbemail+"','"+title+"','"+priority+"','"+type+"','"+description+"','"+s1+"','"+phone+"')";
                                c.s.executeUpdate(q1);
                                
	    			JOptionPane.showMessageDialog(null, "Ticket Raised Successfully");
                                setVisible(false);
	    		}catch(SQLException e1){
	    			System.out.println(e1.getMessage());
	    		}
		    		catch(NumberFormatException s){
		    			JOptionPane.showMessageDialog(null, "Please enter a valid Title");
			}
			}
		});
		btnNewButton.setBounds(100, 430, 120, 30);
                btnNewButton.setBackground(Color.BLACK);
                btnNewButton.setForeground(Color.WHITE);
		contentPane.add(btnNewButton);
		
		JButton btnExit = new JButton("Back");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            setVisible(false);
			}
		}); 
		btnExit.setBounds(260, 430, 120, 30);
                btnExit.setBackground(Color.BLACK);
                btnExit.setForeground(Color.WHITE);
		contentPane.add(btnExit);
                
                getContentPane().setBackground(Color.WHITE);
                
             //   sendTicketNotification("kamaljangir9521@gmail.com", "Technical Issue: Unable to Access Feature X", "Description of the issue...");
	}
        
       /* private void sendTicketNotification(String email, String subject, String body) {
                EmailSender.sendEmail(email, subject, body);
                }
                
                private String getUserEmail(String email) {
        String userEmail = null;
        // Connect to the database and retrieve user's email
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/kamal", "root", "");
            String query = "SELECT email FROM tickets WHERE email = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                userEmail = resultSet.getString("email");
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userEmail;
    }*/
}