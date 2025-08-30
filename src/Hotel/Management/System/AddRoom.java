package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRoom extends JFrame implements ActionListener {
    JTextField t2, t4;
    JComboBox t3,t5,t6;
    JButton b1,b2;
    AddRoom(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,875,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel L1=new JLabel("Add Rooms");
        L1.setBounds(194,10,160,22);
        L1.setFont(new Font("Tahoma",Font.BOLD,22));
        L1.setForeground(Color.white);
        panel.add(L1);

        JLabel L2=new JLabel("Room No. :-");
        L2.setBounds(64,70,152,22);
        L2.setFont(new Font("Tahoma",Font.BOLD,14));
        L2.setForeground(Color.white);
        panel.add(L2);

        t2=new JTextField();
        t2.setBounds(200,70,156,20);
        t2.setFont(new Font("Tahoma",Font.PLAIN,14));
        t2.setForeground(Color.white);
        t2.setBackground(new Color(16,108,115));
        panel.add(t2);

        JLabel L3=new JLabel("Availability :-");
        L3.setBounds(64,110,152,22);
        L3.setFont(new Font("Tahoma",Font.BOLD,14));
        L3.setForeground(Color.white);
        panel.add(L3);

        t3=new JComboBox(new String[]{"Available","Occupied"});
        t3.setBounds(200,110,156,20);
        t3.setFont(new Font("Tahoma",Font.PLAIN,14));
        t3.setForeground(Color.white);
        t3.setBackground(new Color(16,108,115));
        panel.add(t3);

        JLabel L4=new JLabel("Price :-");
        L4.setBounds(64,150,152,22);
        L4.setFont(new Font("Tahoma",Font.BOLD,14));
        L4.setForeground(Color.white);
        panel.add(L4);

        t4=new JTextField();
        t4.setBounds(200,150,156,20);
        t4.setFont(new Font("Tahoma",Font.PLAIN,14));
        t4.setForeground(Color.white);
        t4.setBackground(new Color(16,108,115));
        panel.add(t4);

        JLabel L5=new JLabel("Cleaning Status");
        L5.setBounds(64,190,152,22);
        L5.setFont(new Font("Tahoma",Font.BOLD,14));
        L5.setForeground(Color.white);
        panel.add(L5);

        t5=new JComboBox(new String[] {"Cleaned","Dirty"});
        t5.setBounds(200,190,156,20);
        t5.setFont(new Font("Tahoma",Font.PLAIN,14));
        t5.setForeground(Color.white);
        t5.setBackground(new Color(16,108,115));
        panel.add(t5);

        JLabel L6=new JLabel("Bed Type");
        L6.setBounds(64,230,152,22);
        L6.setFont(new Font("Tahoma",Font.BOLD,14));
        L6.setForeground(Color.white);
        panel.add(L6);

        t6=new JComboBox(new String[] {"Single Bed","Double Bed"});
        t6.setBounds(200,230,156,20);
        t6.setFont(new Font("Tahoma",Font.PLAIN,14));
        t6.setForeground(Color.white);
        t6.setBackground(new Color(16,108,115));
        panel.add(t6);

        b1=new JButton("ADD");
        b1.setBounds(64,321,111,33);
        b1.setForeground(Color.white);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        panel.add(b1);

        b2=new JButton("Back");
        b2.setBounds(198,321,111,33);
        b2.setForeground(Color.white);
        b2.setBackground(Color.BLACK);
        b2.addActionListener(this);
        panel.add(b2);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png"));
        Image image=imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel l1=new JLabel(imageIcon1);
        l1.setBounds(500,60,300,300);
        panel.add(l1);

        setUndecorated(true);
        setLocation(20,100);
        setLayout(null);
        setSize(885,500);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==b1){
            try{
                con c=new con();

                //get all the data from textfield and combobox and stpre them in string variables
                String room=t2.getText();
                String ava=(String)t3.getSelectedItem();//typecasting , forcefully converted to String
                String status=(String)t5.getSelectedItem();
                String price=t4.getText();
                String type=(String)t6.getSelectedItem();

                //query run for add all data into DB
                String q="insert into room values('"+room+"','"+ava+"','"+status+"','"+price+"','"+type+"')";
                c.statement.executeUpdate(q);

                //if query successfully run then shoe messege :-
                JOptionPane.showMessageDialog(null,"successfully added");
                //frame closed
                this.setVisible(false);
            } catch (Exception ex) {
               ex.printStackTrace();
            }
        }
        else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddRoom();
    }
}
