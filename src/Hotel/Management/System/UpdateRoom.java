package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateRoom extends JFrame {
    UpdateRoom(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,940,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/update.png"));
        Image image=imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel label=new JLabel(imageIcon1);
        label.setBounds(500,60,300,300);
        panel.add(label);

        JLabel label1=new JLabel("Update room Status");
        label1.setBounds(124,11,222,25);
        label1.setFont(new Font("Tahoma",Font.BOLD,20));
        label1.setForeground(Color.white);
        panel.add(label1);

        JLabel label2=new JLabel("ID:-");
        label2.setBounds(25,85,46,14);
        label2.setFont(new Font("Tahoma",Font.PLAIN,14));
        label2.setForeground(Color.white);
        panel.add(label2);

        Choice c=new Choice();
        c.setBounds(248,85,140,20);
        panel.add(c);

        try {
            con ce=new con();
            ResultSet resultSet=ce.statement.executeQuery("Select * from Customer");
            while(resultSet.next()){
                c.add(resultSet.getString("Number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        JLabel label3=new JLabel("RoomNo:-");
        label3.setBounds(25,129,107,14);
        label3.setFont(new Font("Tahoma",Font.PLAIN,14));
        label3.setForeground(Color.white);
        panel.add(label3);

        JTextField textField3=new JTextField();
        textField3.setBounds(248,129,140,20);
        panel.add(textField3);

        JLabel label4=new JLabel("Available");
        label4.setBounds(25,174,97,14);
        label4.setFont(new Font("Tahoma",Font.PLAIN,14));
        label4.setForeground(Color.white);
        panel.add(label4);

        JTextField textField4=new JTextField();
        textField4.setBounds(248,174,140,20);
        panel.add(textField4);

        JLabel label5=new JLabel("Clean Status");
        label5.setBounds(25,216,97,14);
        label5.setFont(new Font("Tahoma",Font.PLAIN,14));
        label5.setForeground(Color.white);
        panel.add(label5);

        JTextField textField5=new JTextField();
        textField5.setBounds(248,216,140,20);
        panel.add(textField5);


        JButton button1=new JButton("Update");
        button1.setBounds(120,315,89,23);
        button1.setBackground(Color.BLACK);
        button1.setForeground(Color.white);
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    con Co=new con();
                    String status=textField5.getText();
                    Co.statement.executeUpdate("Update room set CleaningSt='"+status+"' where RoomNo="+textField3.getText());
                    JOptionPane.showMessageDialog(null,"Update success");
                    setVisible(false);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        panel.add(button1);

        JButton button2=new JButton("Back");
        button2.setBounds(180,355,89,23);
        button2.setBackground(Color.BLACK);
        button2.setForeground(Color.white);
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        panel.add(button2);

        JButton button3=new JButton("Check");
        button3.setBounds(60,355,89,23);
        button3.setBackground(Color.BLACK);
        button3.setForeground(Color.white);
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id=c.getSelectedItem();
                String q="select * from customer where number='"+id+"'";

                try{
                    con c=new con();
                    ResultSet resultSet=c.statement.executeQuery(q);
                    while (resultSet.next()){
                        textField3.setText(resultSet.getString("room"));
                    }
                    ResultSet resultSet1=c.statement.executeQuery("select * from room where RoomNo='"+textField3.getText()+"'");
                    while (resultSet1.next()){
                        textField4.setText(resultSet1.getString("Available"));
                        textField5.setText(resultSet1.getString("CleaningSt"));
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        panel.add(button3);



        setLayout(null);
        setSize(950,450);
        setLocation(400,200);
        setVisible(true);
    }
    public static void main(String[] args) {
     new UpdateRoom();
    }
}
