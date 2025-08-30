package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class PickUp extends JFrame {
    PickUp(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,790,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel pk=new JLabel("PickUp service");
        pk.setBounds(90,11,160,25);
        pk.setForeground(Color.white);
        pk.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(pk);

        JLabel toc=new JLabel("Type of Cars");
        toc.setBounds(32,96,89,14);
        toc.setForeground(Color.white);
        toc.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(toc);

        Choice ch=new Choice();
        ch.setBounds(140,96,150,25);
        panel.add(ch);

        try{
            con c=new con();
            ResultSet resultSet=c.statement.executeQuery("select * from driver");
            while(resultSet.next()){
                ch.add(resultSet.getString("CAR"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table=new JTable();
        table.setBounds(10,233,800,250);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.white);
        panel.add(table);

        try{
            con c=new con();
            String q="select * from driver";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel name=new JLabel("Name");
        name.setBounds(24,208,46,14);
        name.setForeground(Color.white);
        panel.add(name);

        JLabel age=new JLabel("AGE");
        age.setBounds(190,208,46,14);
        age.setForeground(Color.white);
        panel.add(age);

        JLabel gn=new JLabel("Gender");
        gn.setBounds(320,208,46,14);
        gn.setForeground(Color.white);
        panel.add(gn);

        JLabel cr=new JLabel("CAR");
        cr.setBounds(450,208,46,14);
        cr.setForeground(Color.white);
        panel.add(cr);

        JLabel av=new JLabel("Availability");
        av.setBounds(560,208,60,14);
        av.setForeground(Color.white);
        panel.add(av);

        JLabel lc=new JLabel("Location");
        lc.setBounds(700,208,50,14);
        lc.setForeground(Color.white);
        panel.add(lc);

        JButton ds=new JButton("Display");
        ds.setBounds(200,500,120,30);
        ds.setForeground(Color.white);
        ds.setBackground(Color.BLACK);
        ds.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q="select * from driver where CAR='"+ ch.getSelectedItem()+"'";
                try{
                    con c=new con();
                    ResultSet resultSet=c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            }
        });
        panel.add(ds);

        JButton bk=new JButton("Back");
        bk.setBounds(420,500,120,30);
        bk.setBackground(Color.BLACK);
        bk.setForeground(Color.white);
        bk.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(bk);



        setUndecorated(true);
        setLayout(null);
        setSize(800,600);
        setLocation(500,100);
        setVisible(true);

    }
    public static void main(String[] args) {
        new PickUp();
    }
}
