/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package help.desk.system;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.border.Border;

public class About extends JFrame implements ActionListener {

    JButton b1;
    JLabel l1;
    Font f, f1, f2;
    TextArea t1;
    String s;

    public About() {

        setLayout(null);
        JButton b1 = new JButton("Exit");
        add(b1);
        b1.setBounds(180, 430, 120, 20);
        b1.addActionListener(this);

        Font f = new Font("RALEWAY", Font.BOLD, 180);
        setFont(f);

        s = "                                    About BNMIT          \n  "
                + "BNMIT – B.N.M Educational Institutions was established by the trust Bhageerathi Bai Narayana Rao Maanay Charities in the year 1972. The Managing Trustee Shri. N. Raghunath Rao Maanay along with Prof. Sunanda P Jadhav the founder Secretary and Principal founded the institution with a focused vision to impart value based quality education irrespective of social, financial or religious status. Prof. Sunanda P. Jadhav strived to provide education at affordable cost especially to the girl child and her unstinted efforts yielded highly commendable results.From a humble beginning the BNM group of Educational Institutions is now a leader in the field of education, providing the most modern education while maintaining the rich cultural heritage of the great India.\n" +
"\n" + "Education starts at BNM offering Montessori system to Tiny Tots at the tender age of two and half years in the BNM Montessori House.BNM is an amalgam of Educational Institutions consisting of BNM Montessori House, BNM Primary School (State Syllabus), BNM High School (State Syllabus), BNM Public School (Central Syllabus), BNM PU College, BNM Degree College and BNM Institute of Technology."
                ;

        TextArea t1 = new TextArea(s, 10, 40, Scrollbar.VERTICAL);
        t1.setEditable(false);
        t1.setBounds(20, 100, 450, 300);

        add(t1);

        Font f1 = new Font("RALEWAY", Font.BOLD, 16);
        t1.setFont(f1);

        Container contentPane = this.getContentPane();
        t1 = new TextArea();

        JLabel l1 = new JLabel("About Project");
        add(l1);
        l1.setBounds(170, 10, 180, 80);
        l1.setForeground(Color.red);

        Font f2 = new Font("RALEWAY", Font.BOLD, 20);
        l1.setFont(f2);

        setBounds(700, 220, 500, 550);

        setLayout(null);
        setVisible(true);
        
    }

    public void actionPerformed(ActionEvent e) {
        dispose();
    }

    public static void main(String args[]) {
        new About().setVisible(true);
    }

}
