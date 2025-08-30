package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ManagerInfo extends JFrame {
    ManagerInfo(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,990,590);
        panel.setBackground(new Color(3,45,48));
        panel.setForeground(Color.white);
        panel.setLayout(null);
        add(panel);

        JTable table=new JTable();
        table.setBounds(10,34,980,450);
        table.setForeground(Color.white);
        table.setBackground(new Color(3,45,48));
        panel.add(table);

        try {
           con c=new con();
           String q="select * from employee where job='Manager'";
           ResultSet resultSet=c.statement.executeQuery(q);
           table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JButton button=new JButton("BACK");
        button.setBounds(350,500,120,30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.white);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(button);

        JLabel label=new JLabel("Name");
        label.setBounds(41,11,70,19);
        label.setForeground(Color.white);
        label.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label);

        JLabel label2=new JLabel("Age");
        label2.setBounds(180,11,70,19);
        label2.setForeground(Color.white);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label2);

        JLabel label3=new JLabel("Gender");
        label3.setBounds(290,11,70,19);
        label3.setForeground(Color.white);
        label3.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label3);


        JLabel label4=new JLabel("JOB");
        label4.setBounds(430,11,70,19);
        label4.setForeground(Color.white);
        label4.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label4);

        JLabel label5=new JLabel("Salary");
        label5.setBounds(545,11,70,19);
        label5.setForeground(Color.white);
        label5.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label5);

        JLabel label6=new JLabel("Contact");
        label6.setBounds(660,11,70,19);
        label6.setForeground(Color.white);
        label6.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label6);

        JLabel label7=new JLabel("Mail");
        label7.setBounds(786,11,70,19);
        label7.setForeground(Color.white);
        label7.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label7);

        JLabel label8=new JLabel("Adhar");
        label8.setBounds(896,11,70,19);
        label8.setForeground(Color.white);
        label8.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label8);

        setUndecorated(true);
        setLayout(null);
        setLocation(430,100);
        setSize(1000,600);
        setVisible(true);
    }
    public static void main(String[] args) {
      new ManagerInfo();
    }
}
