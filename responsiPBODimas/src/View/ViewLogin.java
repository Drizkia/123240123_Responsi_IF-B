/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Lenovo
 */
public class ViewLogin extends JFrame {
    public JTextField tfUsername = new JTextField();
    public JPasswordField pfPassword = new JPasswordField();
    public JButton btnLogin = new JButton("LOGIN");
    
    public ViewLogin() {
        setTitle("LOGIN");
        setSize(415, 340);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JLabel lbTitle = new JLabel("Selamat Datang");
        lbTitle.setFont(new Font("SansSerif", Font.BOLD,26));
        lbTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lbTitle.setBounds(40,25,320,40);
        add(lbTitle);
        
        JLabel lbUsername = new JLabel("Username");
        lbUsername.setFont(new Font("SansSerif", Font.BOLD,12));
        lbUsername.setBounds(40,80,320,20);
        add(lbUsername);
        tfUsername.setBounds(40,105,320,30);
        add(tfUsername);
      
        JLabel lbPassword = new JLabel("password");
        lbPassword.setFont(new Font("SansSerif", Font.BOLD,12));
        lbPassword.setBounds(40,145,320,20);
        add(lbPassword);
        pfPassword.setBounds(40,170,320,30);
        add(pfPassword);
        btnLogin.setBounds(40,215,320,35);
        add(btnLogin);
        setVisible(true); 
    }
}
