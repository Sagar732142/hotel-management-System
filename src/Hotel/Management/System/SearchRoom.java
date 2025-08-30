package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom extends JFrame {
    JCheckBox checkBox;
    Choice choice;
    JTable table;
    JButton Add,BACK;
    SearchRoom(){
        JPanel panel=new JPanel();
        panel.setBackground(new Color(3,45,48));
        panel.setBounds(5,5,690,490);
        panel.setLayout(null);
        add(panel);

        JLabel searchforRoom=new JLabel("Search for Room");
        searchforRoom.setBounds(250,11,186,31);
        searchforRoom.setForeground(Color.white);
        searchforRoom.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(searchforRoom);

        JLabel rbt=new JLabel("Room bed type");
        rbt.setBounds(50,73,120,20);
        rbt.setForeground(Color.white);
        rbt.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(rbt);

        JLabel rn=new JLabel("RoomNo");
        rn.setBounds(23,162,100,20);
        rn.setForeground(Color.white);
        rn.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(rn);

        JLabel avb=new JLabel("Availability");
        avb.setBounds(175,162,120,20);
        avb.setForeground(Color.white);
        avb.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(avb);

        JLabel st=new JLabel("Clean Status");
        st.setBounds(300,162,120,20);
        st.setForeground(Color.white);
        st.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(st);

        JLabel ps=new JLabel("Price");
        ps.setBounds(450,162,120,20);
        ps.setForeground(Color.white);
        ps.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(ps);

        JLabel bd=new JLabel("Bed type");
        bd.setBounds(570,162,120,20);
        bd.setForeground(Color.white);
        bd.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(bd);





        checkBox=new JCheckBox("Only Display Availabe");
        checkBox.setBounds(400,69,205,23);
        checkBox.setForeground(Color.white);
        checkBox.setBackground(new Color(3,45,48));
        panel.add(checkBox);

        choice = new Choice();
        choice.add("Single bed");
        choice.add("Double bed");
        choice.setBounds(170,70,120,20);
        panel.add(choice);

        table=new JTable();
        table.setBounds(0,187,700,150);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.white);
        panel.add(table);

        try{
            con c=new con();
            String q="select * from room";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        Add=new JButton("Search");
        Add.setBounds(200,400,120,30);
        Add.setBackground(Color.BLACK);
        Add.setForeground(Color.white);
        Add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                    String q="Select * from room where Bed_type='"+choice.getSelectedItem()+"'";
                    String q1="Select * from room where Available='Available' and Bed_type='"+choice.getSelectedItem()+"'";
                    try{
                        con c=new con();
                        ResultSet resultSet=c.statement.executeQuery(q);
                        table.setModel(DbUtils.resultSetToTableModel(resultSet));

                        if(checkBox.isSelected()){
                            ResultSet resultSet1=c.statement.executeQuery(q1);
                            table.setModel(DbUtils.resultSetToTableModel(resultSet1));
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }

            }
        });
        panel.add(Add);

        BACK=new JButton("Back");
        BACK.setBounds(380,400,120,30);
        BACK.setBackground(Color.BLACK);
        BACK.setForeground(Color.white);
        BACK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(BACK);

        setUndecorated(true);
        setLayout(null);
        setLocation(500,200);
        setSize(700,500);
        setVisible(true);
    }
    public static void main(String[] args) {
        new SearchRoom();
    }
}
