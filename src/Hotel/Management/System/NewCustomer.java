package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NewCustomer extends JFrame{
    JComboBox comboBox;
    JTextField T1,T2,T3,T4;
    JRadioButton R1,R2;
    Choice C1;
    JLabel date;
    JButton add,Back;
    NewCustomer(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setLayout(null);
        panel.setBackground(new Color(3,44,48));
        add(panel);

        JLabel label1=new JLabel("New Customer Form");
        label1.setBounds(118,11,260,53);
        label1.setFont(new Font("Tahoma",Font.BOLD,20));
        label1.setForeground(Color.white);
        panel.add(label1);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/customer.png"));
        Image image=imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel imglable=new JLabel(imageIcon1);
        imglable.setBounds(550,150,200,200);
        panel.add(imglable);

        JLabel labelid=new JLabel("ID:-");
        labelid.setBounds(35,76,200,14);
        labelid.setForeground(Color.white);
        labelid.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labelid);

        comboBox=new JComboBox(new String[]{"Passport","Voter id","Adhar","Driving Licence"});
        comboBox.setBounds(271,73,150,25);
        comboBox.setBackground(new Color(3,45,48));
        comboBox.setFont(new Font("Tahoma",Font.PLAIN,14));
        comboBox.setForeground(Color.white);
        panel.add(comboBox);

        JLabel labelNumber=new JLabel("Number:-");
        labelNumber.setBounds(35,111,200,14);
        labelNumber.setForeground(Color.white);
        labelNumber.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labelNumber);

        T1=new JTextField();
        T1.setBounds(271,111,150,25);
        T1.setFont(new Font("Tahoma",Font.PLAIN,14));
        T1.setBackground(new Color(3,45,48));
        T1.setForeground(Color.white);
        panel.add(T1);

        JLabel labelName=new JLabel("Name:-");
        labelName.setBounds(35,151,200,14);
        labelName.setForeground(Color.white);
        labelName.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labelName);

        T2=new JTextField();
        T2.setBounds(271,151,150,25);
        T2.setFont(new Font("Tahoma",Font.PLAIN,14));
        T2.setBackground(new Color(3,45,48));
        T2.setForeground(Color.white);
        panel.add(T2);

        JLabel labelgender=new JLabel("Gender:-");
        labelgender.setBounds(35,191,200,14);
        labelgender.setForeground(Color.white);
        labelgender.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labelgender);

        R1=new JRadioButton("Male");
        R1.setFont(new Font("Tahoma",Font.BOLD,14));
        R1.setForeground(Color.white);
        R1.setBackground(new Color(3,45,48));
        R1.setBounds(271,191,80,12);
        panel.add(R1);

        R2=new JRadioButton("Female");
        R2.setFont(new Font("Tahoma",Font.BOLD,14));
        R2.setForeground(Color.white);
        R2.setBackground(new Color(3,45,48));
        R2.setBounds(350,191,80,12);
        panel.add(R2);

        JLabel labelcountry=new JLabel("Country:-");
        labelcountry.setBounds(35,231,200,14);
        labelcountry.setForeground(Color.white);
        labelcountry.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labelcountry);

        T3=new JTextField();
        T3.setBounds(271,231,150,25);
        T3.setFont(new Font("Tahoma",Font.PLAIN,14));
        T3.setBackground(new Color(3,45,48));
        T3.setForeground(Color.white);
        panel.add(T3);

        JLabel labelrom=new JLabel("Room no:-");
        labelrom.setBounds(35,274,200,14);
        labelrom.setForeground(Color.white);
        labelrom.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labelrom);

        C1=new Choice();
        try {
            con c=new con();
            ResultSet resultSet=c.statement.executeQuery("select * from Room");
            while (resultSet.next()){
                C1.add(resultSet.getString("RoomNo"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        C1.setBounds(271,274,150,20);
        C1.setFont(new Font("Tahoma",Font.BOLD,14));
        C1.setForeground(Color.WHITE);
        C1.setBackground(new Color(3,45,48));
        panel.add(C1);

        JLabel labelCIS=new JLabel("Checked in:-");
        labelCIS.setBounds(35,316,200,14);
        labelCIS.setForeground(Color.white);
        labelCIS.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labelCIS);

        Date date1=new Date();//fom util packege


        date=new JLabel(""+date1);
        date.setBounds(271,316,200,14);
        date.setForeground(Color.white);
        date.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(date);

        JLabel labeldeposit=new JLabel("Deposit");
        labeldeposit.setBounds(35,359,200,14);
        labeldeposit.setForeground(Color.white);
        labeldeposit.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(labeldeposit);

        T4=new JTextField();
        T4.setBounds(271,359,150,25);
        T4.setFont(new Font("Tahoma",Font.PLAIN,14));
        T4.setBackground(new Color(3,45,48));
        T4.setForeground(Color.white);
        panel.add(T4);

        add=new JButton("ADD");
        add.setBounds(100,430,120,30);
        add.setForeground(Color.white);
        add.setBackground(Color.BLACK);
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                con c=new con();
                String radioBtn=null;
                if(R1.isSelected()){
                    radioBtn="Male";
                }
                else if (R2.isSelected()) {
                    radioBtn="Female";
                }

                String s1=(String)comboBox.getSelectedItem();
                String s2=T1.getText();
                String s3=T2.getText();
                String s4=radioBtn;
                String s5=T3.getText();
                String s6=C1.getSelectedItem();
                String s7=date.getText();
                String s8=T4.getText();

                try{
                    String q="insert into Customer values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
                    String q1="update Room set Available='Occupide' where RoomNo="+s6;

                    c.statement.executeUpdate(q);
                    c.statement.executeUpdate(q1);
                    JOptionPane.showMessageDialog(null,"Added Successfully");
                    setVisible(false);

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        panel.add(add);

        Back=new JButton("BACK");
        Back.setBounds(260,430,120,30);
        Back.setForeground(Color.white);
        Back.setBackground(Color.BLACK);
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(Back);




        setLayout(null);
        setLocation(500,150);
        setSize(850,550);
        setVisible(true);

    }

//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if(e.getSource()==add){
//            con c=new con();
//            String radioBtn=null;
//            if(R1.isSelected()){
//                radioBtn="Male";
//            }
//            else if (R2.isSelected()) {
//                radioBtn="Female";
//            }
//
//            String s1=(String)comboBox.getSelectedItem();
//            String s2=T1.getText();
//            String s3=T2.getText();
//            String s4=radioBtn;
//            String s5=T3.getText();
//            String s6=C1.getSelectedItem();
//            String s7=date.getText();
//            String s8=T4.getText();
//
//            try{
//                String q="insert into Customer values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
//                String q1="update Room set Available='Occupide' where RoomNo="+s6;
//
//                c.statement.executeUpdate(q);
//                c.statement.executeUpdate(q1);
//                JOptionPane.showMessageDialog(null,"Added Successfully");
//
//            } catch (Exception ex) {
//                ex.printStackTrace();
//            }
//        }
//    }

    public static void main(String[] args) {
        new NewCustomer();
    }
}
