package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class CheckOut extends JFrame {
    CheckOut(){
        Panel panel=new Panel();
        panel.setBounds(5,5,790,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel label=new JLabel("Check-Out");
        label.setBounds(100,20,170,30);
        label.setFont(new Font("Tahoma",Font.BOLD,20));
        label.setForeground(Color.white);
        panel.add(label);

        JLabel Cusid=new JLabel("Customer Id:-");
        Cusid.setBounds(30,80,150,30);
        Cusid.setFont(new Font("Tahoma",Font.BOLD,15));
        Cusid.setForeground(Color.white);
        panel.add(Cusid);

        Choice customer=new Choice();
        customer.setBounds(200,80,150,30);
        panel.add(customer);

        JLabel roomno=new JLabel("Room No:-");
        roomno.setBounds(30,130,150,30);
        roomno.setFont(new Font("Tahoma",Font.BOLD,15));
        roomno.setForeground(Color.white);
        panel.add(roomno);

        JLabel LroomNo=new JLabel();
        LroomNo.setBounds(200,130,150,30);
        LroomNo.setFont(new Font("Tahoma",Font.BOLD,15));
        LroomNo.setForeground(Color.white);
        panel.add(LroomNo);

        JLabel Ckin=new JLabel("Check_in Time:-");
        Ckin.setBounds(30,180,150,30);
        Ckin.setFont(new Font("Tahoma",Font.BOLD,15));
        Ckin.setForeground(Color.white);
        panel.add(Ckin);

        JLabel lableCkinT=new JLabel();
        lableCkinT.setBounds(200,180,150,30);
        lableCkinT.setFont(new Font("Tahoma",Font.BOLD,15));
        lableCkinT.setForeground(Color.white);
        panel.add(lableCkinT);

        JLabel CkoutT=new JLabel("Check-out Time:-");
        CkoutT.setBounds(30,230,150,30);
        CkoutT.setFont(new Font("Tahoma",Font.BOLD,15));
        CkoutT.setForeground(Color.white);
        panel.add(CkoutT);

        Date date=new Date();


        JLabel lableCkoutT=new JLabel(" "+date);
        lableCkoutT.setBounds(200,230,200,30);
        lableCkoutT.setFont(new Font("Tahoma",Font.BOLD,15));
        lableCkoutT.setForeground(Color.white);
        panel.add(lableCkoutT);

        try{
            con c=new con();
            ResultSet resultSet=c.statement.executeQuery("select * from customer");
            while(resultSet.next()){
                customer.add(resultSet.getString("number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JButton Checkout=new JButton("Check-out");
        Checkout.setBounds(30,300,120,30);
        Checkout.setForeground(Color.white);
        Checkout.setBackground(Color.BLACK);
        Checkout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    con cv=new con();
                    cv.statement.executeUpdate("delete from customer where number='"+customer.getSelectedItem()+"'");
                    cv.statement.executeUpdate("update room set available='available' where Roomno='"+LroomNo.getText()+"'");
                    JOptionPane.showMessageDialog(null,"DONE");
                    setVisible(false);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        panel.add(Checkout);

        JButton Check=new JButton("Check");
        Check.setBounds(300,300,120,30);
        Check.setBackground(Color.BLACK);
        Check.setForeground(Color.white);
        Check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                con c=new con();
                try {
                    ResultSet resultSet=c.statement.executeQuery("select * from customer where number='"+customer.getSelectedItem()+"'");
                    while (resultSet.next()){
                        LroomNo.setText(resultSet.getString("room"));
                        lableCkinT.setText(resultSet.getString("checkin"));

                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        panel.add(Check);

        JButton back=new JButton("Back");
        back.setBounds(170,300,120,30);
        back.setForeground(Color.white);
        back.setBackground(Color.BLACK);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(back);


        setUndecorated(true);
        setLayout(null);
        setLocation(500,210);
        setSize(800,500);
        setVisible(true);

    }
    public static void main(String[] args) {
        new CheckOut();
    }
}
