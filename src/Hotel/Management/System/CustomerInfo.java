package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CustomerInfo extends JFrame {
    CustomerInfo(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JTable table=new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.white);
        panel.add(table);

        try {
            con c=new con();
            String q="Select * from customer";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel id=new JLabel("ID");
        id.setBounds(31,11,100,14);
        id.setForeground(Color.white);
        id.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(id);

        JLabel number=new JLabel("Number");
        number.setBounds(150,11,100,14);
        number.setForeground(Color.white);
        number.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(number);

        JLabel nm=new JLabel("Name");
        nm.setBounds(270,11,100,14);
        nm.setForeground(Color.white);
        nm.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(nm);

        JLabel gn=new JLabel("Gender");
        gn.setBounds(360,11,100,14);
        gn.setForeground(Color.white);
        gn.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(gn);

        JLabel Cn=new JLabel("Country");
        Cn.setBounds(480,11,100,25);
        Cn.setForeground(Color.white);
        Cn.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(Cn);

        JLabel rm=new JLabel("Room");
        rm.setBounds(600,11,100,14);
        rm.setForeground(Color.white);
        rm.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(rm);

        JLabel ce=new JLabel("Deposit");
        ce.setBounds(680,11,100,25);
        ce.setForeground(Color.white);
        ce.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(ce);

        JLabel ds=new JLabel("Deposit");
        ds.setBounds(800,11,100,14);
        ds.setForeground(Color.white);
        ds.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(ds);

        JButton button=new JButton("Back");
        button.setBounds(400,510,120,30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.white);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(button);


        setUndecorated(true);
        setLayout(null);
        setSize(900,600);
        setLocation(500,100);
        setVisible(true);
    }
    public static void main(String[] args) {
        new CustomerInfo();
    }
}
