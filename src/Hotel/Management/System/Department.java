package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {
    Department(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,690,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JTable table=new JTable();
        table.setBounds(0,40,700,350);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.white);
        panel.add(table);

        try{
            con c=new con();
            String dept_info="select * from department";
            ResultSet resultSet=c.statement.executeQuery(dept_info);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }
        JLabel l1=new JLabel("Department");
        l1.setBounds(145,11,105,20);
        l1.setForeground(Color.white);
        l1.setFont(new Font("Tahoma",Font.ITALIC,14));
        panel.add(l1);

        JLabel l2=new JLabel("Budget");
        l2.setBounds(500,11,105,20);
        l2.setForeground(Color.white);
        l2.setFont(new Font("Tahoma",Font.ITALIC,14));
        panel.add(l2);

        JButton back=new JButton("BACK");
        back.setBounds(400,410,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                    setVisible(false);
            }
        });
        panel.add(back);

        setUndecorated(true);
        setLayout(null);
        setLocation(550,150);
        setSize(700,500);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Department();
    }
}
