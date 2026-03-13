/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loginbutton;

/**
 *
 * @author phath
 */import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class LoginButton {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        JFrame frame = new JFrame("Login Panel");
        frame.setSize(400,300);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        
        panel.setLayout(null);
        
        JLabel title = new JLabel("Login");
        title.setBounds(150,10,100,25);
        panel.add(title);
        
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30,50,80,25);
        panel.add(userLabel);
       
        
        JTextField userText = new JTextField();
        userText.setBounds(120,50,150,25);
        panel.add(userText);
        
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30,90,80,25);
        panel.add(passLabel);
        
        
        JPasswordField passText = new JPasswordField();
        passText.setBounds(120,90,150,25);
        panel.add(passText);
        
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(120,130,100,30);
        panel.add(loginButton);
        
        JLabel message = new JLabel("");
        message.setBounds(90,170,200,25);
        panel.add(message);
        
        loginButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                message.setText("The Login Button is working");
            }
        });
        
        frame.add(panel);
        frame.setVisible(true);
                        
            }
        }
        
        
    
    

