package Hotel.Management.System;


import javax.swing.*;

public class Splash extends JFrame {
    Splash(){
        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/splash.gif"));//set gif to the label
        JLabel label=new JLabel(imageIcon);
        label.setBounds(0,0,850,620);
        add(label);

        setLayout(null);
        setLocation(320,100);
        setSize(850,620);
        setVisible(true);//for visible the label

        try{//try catch block for shut down the label after 5sec
            Thread.sleep(5000);
            new Login();
            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args){
        new Splash();
    }
}
