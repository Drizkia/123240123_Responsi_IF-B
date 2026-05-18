/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Model.Connector;
import Model.Data.User;
import View.ViewLogin;
import View.ViewMenu;

import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Lenovo
 */
public class ControllerLogin {
    Connection conn;
    
    public ControllerLogin(ViewLogin view) {
        conn = Connector.connect();
        view.btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = view.tfUsername.getText();
                String password = new String(view.pfPassword.getPassword());
                
                if(username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "username/Password gabole kosong");
                    return;
                }
                
                try{
                    String query = "SELECT * FROM users WHERE username=? AND password=?";
                    PreparedStatement ps = conn.prepareStatement(query);
                    ps.setString(1, username);
                    ps.setString(2, password);
                    ResultSet rs = ps.executeQuery();
                    
                    if(rs.next()) {
                        User longgedInUser = new User();
                        longgedInUser.setUsername(rs.getString("username"));
                        longgedInUser.setPassword(rs.getString("password"));
                        longgedInUser.setName(rs.getString("username"));
                        
                        JOptionPane.showMessageDialog(null, "Login berhasil, Welcome " + longgedInUser.getName());
                        
                        ViewMenu menu = new ViewMenu(longgedInUser.getName());
                        new ControllerMenu(menu);
                        
                        view.dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Username/Password salah");
                    }
                } catch(Exception ex) {
                    ex.printStackTrace();
                }
            } 
        });
    }
}
