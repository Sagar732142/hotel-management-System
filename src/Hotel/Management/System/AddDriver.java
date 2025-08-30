package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddDriver extends JFrame implements ActionListener{
    JTextField T1,T2,T3;
    JComboBox gender,CarDetails,Aveilable;
    JButton Add,Back;
    AddDriver(){
        JPanel P1=new JPanel();
        P1.setBounds(5,5,890,490);
        P1.setBackground(new Color(3,45,48));
        P1.setLayout(null);
        add(P1);

        JLabel L1=new JLabel("Add Drivers");
        L1.setBounds(194,10,200,22);
        L1.setFont(new Font("Tahoma",Font.BOLD,22));
        L1.setForeground(Color.white);
        P1.add(L1);

        JLabel name=new JLabel("Name:-");
        name.setBounds(64,70,102,22);
        name.setFont(new Font("Tahoma",Font.BOLD,16));
        name.setForeground(Color.white);
        P1.add(name);

        T1=new JTextField();
        T1.setBounds(174,70,160,22);
        T1.setForeground(Color.white);
        T1.setBackground(new Color(16,108,115));
        T1.setFont(new Font("Tahoma",Font.BOLD,16));
        P1.add(T1);

        JLabel age=new JLabel("Age:-");
        age.setBounds(64,110,102,22);
        age.setFont(new Font("Tahoma",Font.BOLD,16));
        age.setForeground(Color.white);
        P1.add(age);

        T2=new JTextField();
        T2.setBounds(174,110,160,22);
        T2.setForeground(Color.white);
        T2.setBackground(new Color(16,108,115));
        T2.setFont(new Font("Tahoma",Font.BOLD,16));
        P1.add(T2);


        JLabel gn=new JLabel("Gender:-");
        gn.setBounds(64,150,102,22);
        gn.setFont(new Font("Tahoma",Font.BOLD,16));
        gn.setForeground(Color.white);
        P1.add(gn);

        gender=new JComboBox(new String[]{"Male","Female"});
        gender.setBounds(174,150,160,22);
        gender.setBackground(new Color(16,108,115));
        gender.setFont(new Font("Tahoma",Font.BOLD, 16));
        gender.setForeground(Color.white);
        P1.add(gender);

        JLabel car=new JLabel("CAR:-");
        car.setBounds(64,190,102,22);
        car.setFont(new Font("Tahoma",Font.BOLD,16));
        car.setForeground(Color.white);
        P1.add(car);

        CarDetails=new JComboBox(new String[]{"Ambasedor","Mahindra Bolero","Maruti WagonR"," Suzuki Swift","Toyota Innova"});
        CarDetails.setBounds(174,190,160,22);
        CarDetails.setBackground(new Color(16,108,115));
        CarDetails.setForeground(Color.white);
        CarDetails.setFont(new Font("Tahoma",Font.BOLD,16));
        P1.add(CarDetails);

        JLabel Ave=new JLabel("Available:-");
        Ave.setBounds(64,230,102,22);
        Ave.setFont(new Font("Tahoma",Font.BOLD,16));
        Ave.setForeground(Color.white);
        P1.add(Ave);

        Aveilable=new JComboBox(new String[]{"NO","YES"});
        Aveilable.setBounds(174,230,160,22);
        Aveilable.setBackground(new Color(16,108,115));
        Aveilable.setForeground(Color.white);
        Aveilable.setFont(new Font("Tahoma",Font.BOLD,16));
        P1.add(Aveilable);

        JLabel Loc=new JLabel("Location:-");
        Loc.setBounds(64,270,102,22);
        Loc.setFont(new Font("Tahoma",Font.BOLD,16));
        Loc.setBackground(new Color(16,108,115));
        Loc.setForeground(Color.white);
        P1.add(Loc);

        T3=new JTextField();
        T3.setBounds(174,270,160,22);
        T3.setBackground(new Color(16,108,115));
        T3.setFont(new Font("Tahoma",Font.BOLD,16));
        T3.setForeground(Color.white);
        P1.add(T3);

        Add=new JButton("ADD");
        Add.setBounds(64,380,111,33);
        Add.setBackground(Color.BLACK);
        Add.setForeground(Color.white);
        Add.setFont(new Font("Tahoma",Font.BOLD,16));
        Add.addActionListener(this);
        P1.add(Add);

        Back=new JButton("BACK");
        Back.setBounds(198,380,111,33);
        Back.setBackground(Color.BLACK);
        Back.setForeground(Color.white);
        Back.setFont(new Font("Tahoma",Font.BOLD,16));
        Back.addActionListener(this);
        P1.add(Back);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
        Image image=imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel jLabel1=new JLabel(imageIcon1);
        jLabel1.setBounds(500,60,300,300);
        P1.add(jLabel1);


        setUndecorated(true);
        setLocation(20,200);
        setLayout(null);
        setSize(900,500);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==Add){
                String Name=T1.getText();
                String age=T2.getText();
                String Gender=(String)gender.getSelectedItem();
                String car=(String)CarDetails.getSelectedItem();
                String Ave=(String) Aveilable.getSelectedItem();
                String Location=T3.getText();
                try{
                    con c=new con();
                    String q="insert into driver values('"+Name+"','"+age+"','"+Gender+"','"+car+"','"+Ave+"','"+Location+"')";
                    c.statement.executeUpdate(q);
                    JOptionPane.showMessageDialog(null,"Driver Added");
                    setVisible(false);
                }catch (Exception ex){
                    ex.printStackTrace();
                }

        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddDriver();
    }
}
