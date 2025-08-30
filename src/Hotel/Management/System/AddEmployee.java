package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEmployee extends JFrame implements ActionListener {
    JTextField N1,A1,S1,C1,AD1,EM1;
    JRadioButton Rbutton1,Rbutton2;
    JComboBox CB1;
    JButton add,back;
    AddEmployee(){

        JPanel Panel=new JPanel();
        Panel.setBounds(5,5,890,490);
        Panel.setLayout(null);
        Panel.setBackground(new Color(8, 56, 57));
        add(Panel);

        JLabel Name=new JLabel("Name:-");
        Name.setBounds(60,30,150,27);
        Name.setFont(new Font("serif",Font.BOLD,17));
        Name.setForeground(Color.white);
        Panel.add(Name);

        N1=new JTextField();
        N1.setBounds(200,30,170,27);
        N1.setBackground(new Color(16,108,115));
        N1.setFont(new Font("Tahoma",Font.BOLD,14));
        N1.setForeground(Color.WHITE);
        Panel.add(N1);

        JLabel Age=new JLabel("Age:-");
        Age.setBounds(60,80,150,27);
        Age.setFont(new Font("serif",Font.BOLD,17));
        Age.setForeground(Color.white);
        Panel.add(Age);

        A1=new JTextField();
        A1.setBounds(200,80,170,27);
        A1.setBackground(new Color(16,108,115));
        A1.setFont(new Font("Tahoma",Font.BOLD,14));
        A1.setForeground(Color.WHITE);
        Panel.add(A1);

        JLabel gn=new JLabel("Gender:-");
        gn.setBounds(60,120,150,27);
        gn.setFont(new Font("serif",Font.BOLD,17));
        gn.setForeground(Color.white);
        Panel.add(gn);

        Rbutton1=new JRadioButton("MALE");
        Rbutton1.setBounds(200,120,70,27);
        Rbutton1.setBackground(new Color(8, 56, 57));
        Rbutton1.setFont(new Font("Tahoma",Font.BOLD,14));
        Rbutton1.setForeground(Color.white);
        Panel.add(Rbutton1);

        Rbutton2=new JRadioButton("FEMALE");
        Rbutton2.setBounds(280,120,100,27);
        Rbutton2.setBackground(new Color(8, 56, 57));
        Rbutton2.setFont(new Font("Tahoma",Font.BOLD,14));
        Rbutton2.setForeground(Color.white);
        Panel.add(Rbutton2);

        JLabel job=new JLabel("JOB:-");
        job.setBounds(60,170,150,27);
        job.setFont(new Font("serif",Font.BOLD,17));
        job.setForeground(Color.WHITE);
        Panel.add(job);

        CB1=new JComboBox(new String[]{"Receptionist","Chef","Driver","House keeping","Kitchen Staff","Room service","Manager","Accountant"});
        CB1.setBounds(200,170,170,30);
        CB1.setBackground(new Color(16,108,115));
        CB1.setFont(new Font("Tahoma",Font.BOLD, 16));
        CB1.setForeground(Color.white);
        Panel.add(CB1);

        JLabel Salary=new JLabel("Salary:-");
        Salary.setBounds(60,220,150,27);
        Salary.setFont(new Font("serif",Font.BOLD,17));
        Salary.setForeground(Color.white);
        Panel.add(Salary);

        S1=new JTextField();
        S1.setBounds(200,220,170,27);
        S1.setBackground(new Color(16,108,115));
        S1.setFont(new Font("Tahoma",Font.BOLD,14));
        S1.setForeground(Color.WHITE);
        Panel.add(S1);

        JLabel Contact=new JLabel("Contact No:-");
        Contact.setBounds(60,270,150,27);
        Contact.setFont(new Font("serif",Font.BOLD,17));
        Contact.setForeground(Color.white);
        Panel.add(Contact);

        C1=new JTextField();
        C1.setBounds(200,270,170,27);
        C1.setBackground(new Color(16,108,115));
        C1.setFont(new Font("Tahoma",Font.BOLD,14));
        C1.setForeground(Color.WHITE);
        Panel.add(C1);

        JLabel Aadhar=new JLabel("Aadhar No:-");
        Aadhar.setBounds(60,320,150,27);
        Aadhar.setFont(new Font("serif",Font.BOLD,17));
        Aadhar.setForeground(Color.white);
        Panel.add(Aadhar);

        AD1=new JTextField();
        AD1.setBounds(200,320,170,27);
        AD1.setBackground(new Color(16,108,115));
        AD1.setFont(new Font("Tahoma",Font.BOLD,14));
        AD1.setForeground(Color.WHITE);
        Panel.add(AD1);

        JLabel email=new JLabel("Email id:-");
        email.setBounds(60,370,150,27);
        email.setFont(new Font("serif",Font.BOLD,17));
        email.setForeground(Color.white);
        Panel.add(email);

        EM1=new JTextField();
        EM1.setBounds(200,370,170,27);
        EM1.setBackground(new Color(16,108,115));
        EM1.setFont(new Font("Tahoma",Font.BOLD,14));
        EM1.setForeground(Color.WHITE);
        Panel.add(EM1);

        JLabel AED=new JLabel("Add Employee Details");
        AED.setBounds(450,24,445,45);
        AED.setFont(new Font("Tahoma",Font.BOLD,30));
        AED.setForeground(Color.white);
        Panel.add(AED);

        add=new JButton("ADD");
        add.setBounds(90,420,100,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.white);
        add.addActionListener(this);
        Panel.add(add);

        back=new JButton("BACK");
        back.setBounds(200,420,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        Panel.add(back);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image image=imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel label=new JLabel(imageIcon1);
        label.setBounds(500,100,300,300);
        Panel.add(label);


        setUndecorated(true);
        setLocation(60,100);
        setLayout(null);
        setSize(900,500);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==add){
            String name= N1.getText();
            String age=A1.getText();
            String salary=S1.getText();
            String phone=C1.getText();
            String mail= EM1.getText();
            String aadhar=AD1.getText();
            String job=(String) CB1.getSelectedItem();
            String gender=null;
            if(Rbutton1.isSelected()){
                gender="Male";
            }
            else if(Rbutton2.isSelected()){
                gender="Female";
            }

            try {
                con c=new con();
                String q="insert into employee values('"+name+"','"+age+"','"+gender+"','"+job+"','"+salary+"','"+phone+"','"+mail+"','"+aadhar+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Employee added");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }

        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}
