package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {
    JTable table;
    JButton back;
    Room(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image image=imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel label=new JLabel(imageIcon1);
        label.setBounds(600,200,200,200);
        panel.add(label);

        table=new JTable();
        table.setBounds(10,40,500,400);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.white);
        //table.setFont();
        panel.add(table);

        try {
            con c=new con();
            String RoomInfo="select * from room";
            ResultSet resultSet=c.statement.executeQuery(RoomInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        back=new JButton("Back");
        back.setBounds(200,500,120,30);
        back.setForeground(Color.white);
        back.setBackground(Color.BLACK);
        back.setFont(new Font("Tahoma",Font.BOLD,15));
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(back);

        JLabel NO=new JLabel("Room No.");
        NO.setBounds(12,15,80,19);
        NO.setForeground(Color.white);
        NO.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(NO);

        JLabel available=new JLabel("Available");
        available.setBounds(119,15,80,19);
        available.setForeground(Color.white);
        available.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(available);

        JLabel cle=new JLabel("Clean Status");
        cle.setBounds(216,15,150,19);
        cle.setForeground(Color.white);
        cle.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(cle);

        JLabel price=new JLabel("Price");
        price.setBounds(330,15,80,19);
        price.setForeground(Color.white);
        price.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(price);

        JLabel bed=new JLabel("Bed type");
        bed.setBounds(417,15,80,19);
        bed.setForeground(Color.white);
        bed.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(bed);

        setUndecorated(true);
        setLayout(null);
        setLocation(500,100);
        setSize(900,600);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Room();
    }
}
