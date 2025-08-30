package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {
    Reception(){
        super("Reception");

        JButton newCustomer=new JButton("New Customer Form");
        newCustomer.setBounds(30,30,200,30);
        newCustomer.setFont(new Font("Tahoma",Font.BOLD,15));
        add(newCustomer);
        newCustomer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new NewCustomer();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton newRooms=new JButton("Rooms");
        newRooms.setBounds(30,70,200,30);
        newRooms.setFont(new Font("Tahoma",Font.BOLD,15));
        add(newRooms);
        newRooms.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new Room();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton newDept=new JButton("Departments");
        newDept.setBounds(30,110,200,30);
        newDept.setFont(new Font("Tahoma",Font.BOLD,15));
        add(newDept);
        newDept.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                        new Department();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton newAllEmp=new JButton("All employee info");
        newAllEmp.setBounds(30,150,200,30);
        newAllEmp.setFont(new Font("Tahoma",Font.BOLD,15));
        add(newAllEmp);
        newAllEmp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                        new Employee();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton CustInfo=new JButton("New Customer info");
        CustInfo.setBounds(30,190,200,30);
        CustInfo.setFont(new Font("Tahoma",Font.BOLD,15));
        add(CustInfo);
        CustInfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new CustomerInfo();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton ManInfo=new JButton("Manager Info");
        ManInfo.setBounds(30,230,200,30);
        ManInfo.setFont(new Font("Tahoma",Font.BOLD,15));
        add(ManInfo);
        ManInfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new ManagerInfo();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton Check=new JButton("Check out");
        Check.setBounds(30,270,200,30);
        Check.setFont(new Font("Tahoma",Font.BOLD,15));
        add(Check);
        Check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new CheckOut();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton UpCheck=new JButton("Update Check in");
        UpCheck.setBounds(30,310,200,30);
        UpCheck.setFont(new Font("Tahoma",Font.BOLD,15));
        add(UpCheck);
        UpCheck.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new UpdateCheck();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton UproooST=new JButton("Update Room Status");
        UproooST.setBounds(30,350,200,30);
        UproooST.setFont(new Font("Tahoma",Font.BOLD,15));
        add(UproooST);
        UproooST.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new UpdateRoom();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton newPick=new JButton("Pick up Service");
        newPick.setBounds(30,390,200,30);
        newPick.setFont(new Font("Tahoma",Font.BOLD,15));
        add(newPick);
        newPick.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new PickUp();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton Rsearch=new JButton("Search rooms");
        Rsearch.setBounds(30,430,200,30);
        Rsearch.setFont(new Font("Tahoma",Font.BOLD,15));
        add(Rsearch);
        Rsearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new SearchRoom();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton logout=new JButton("Log out");
        logout.setBounds(30,470,95,30);
        logout.setFont(new Font("Tahoma",Font.BOLD,15));
        add(logout);
        logout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    System.exit(10);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton back=new JButton("BACK");
        back.setBounds(140,470,95,30);
        back.setFont(new Font("Tahoma",Font.BOLD,15));
        add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    setVisible(false);
                    new Dashboard();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });



        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/log2.gif"));
        JLabel label=new JLabel(imageIcon);
        label.setBounds(10,470,320,320);
        add(label);

        ImageIcon newImage=new ImageIcon(ClassLoader.getSystemResource("icon/weol.gif"));
        JLabel newLb=new JLabel(newImage);
        newLb.setBounds(600, 100,400,400);
        add(newLb);



        getContentPane().setBackground(new Color(25,30,51));
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Reception();
    }
}
