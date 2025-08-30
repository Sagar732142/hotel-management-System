package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Admin extends JFrame{

    JButton add_Employee,add_Room,add_Driver,log_out,Back;

    Admin(){
        super("Admin page");

        add_Employee=new JButton("Add Employee");
        add_Employee.setBounds(250,230,200,30);
        add_Employee.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Employee.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddEmployee();
            }
        });
        add(add_Employee);

        add_Room=new JButton("Add Rooms");
        add_Room.setBounds(250,380,200,30);
        add_Room.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Room.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddRoom();
            }
        });
        add(add_Room);

        add_Driver=new JButton("Add Drivers");
        add_Driver.setBounds(250,530,200,30);
        add_Driver.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Driver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddDriver();
            }
        });
        add(add_Driver);

        log_out=new JButton("LogOut");
        log_out.setBounds(10,700,95,30);
        log_out.setBackground(Color.black);
        log_out.setForeground(Color.white);
        log_out.setFont(new Font("Tahoma",Font.BOLD,15));
        log_out.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        add(log_out);

        Back=new JButton("Back");
        Back.setBounds(110,700,95,30);
        Back.setForeground(Color.white);
        Back.setBackground(Color.BLACK);
        Back.setFont(new Font("Tahoma",Font.BOLD,15));
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Dashboard();
                setVisible(false);
            }
        });
        add(Back);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/employees.png"));
        Image l11=i1.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon=new ImageIcon(l11);
        JLabel label=new JLabel(imageIcon);
        label.setBounds(70,180,120,120);
        add(label);


        ImageIcon i2=new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image l22=i2.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2=new ImageIcon(l22);
        JLabel label2=new JLabel(imageIcon2);
        label2.setBounds(70,340,120,120);
        add(label2);

        ImageIcon i3=new ImageIcon(ClassLoader.getSystemResource("icon/driver.png"));
        Image l33=i3.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon3=new ImageIcon(l33);
        JLabel label3=new JLabel(imageIcon3);
        label3.setBounds(70,500,120,120);
        add(label3);


        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("icon/log2.gif"));
        Image l44=i4.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon imageIcon4=new ImageIcon(l44);
        JLabel label4=new JLabel(imageIcon4);
        label4.setBounds(900,200,500,500);
        add(label4);


        getContentPane().setBackground(new Color(25,30,51));
        setLayout(null);
        setSize(1950,1097);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


    }



    public static void main(String[] args) {
        new Admin();
    }
}
