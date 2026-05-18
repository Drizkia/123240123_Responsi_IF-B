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
public class ViewMenu extends JFrame {
    public JLabel lbWelcome = new JLabel();
    public JLabel lbSub = new JLabel("Pilih untuk melanjutkan");
    public JButton btnMahasiswa = new JButton("Mahasiswa");
    public JButton btnDosen = new JButton("Dosen");
    public JButton btnLogout = new JButton("Logout");
    public ViewMenu(String username) {
        setTitle("Menu page");
        setSize(415, 340);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        lbWelcome.setText("Selamat Datang! " + username);
        lbWelcome.setFont(new Font("SansSerif", Font.BOLD,22));
        lbWelcome.setHorizontalAlignment(SwingConstants.CENTER);
        lbWelcome.setBounds(20,30,375,20);
        add(lbWelcome);
        
        lbSub.setFont(new Font("SansSerif", Font.BOLD,12));
        lbSub.setHorizontalAlignment(SwingConstants.CENTER);
        lbSub.setBounds(20, 75,375,20);
        add(lbSub);
        
        
        btnMahasiswa.setBounds(40,110,320,35);
        add(btnMahasiswa);
        btnDosen.setBounds(40,155,320,35);  
        add(btnDosen);
        btnLogout.setBounds(40,200,320,35);
        add(btnLogout);
        
        setVisible(true);
    }
}
