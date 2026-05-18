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
public class ViewMahasiswa extends JFrame{
    public JTextField tfNama = new JTextField();
    public JTextField tfNim = new JTextField();
    public JTextField tfAngkatan = new JTextField();
    public JTextField tfSearch = new JTextField();
    public JButton btnTambah = new JButton("Tambah");
    public JButton btnEdit = new JButton("Edit");
    public JButton btnHapus = new JButton("Hapus");
    public JButton btnBack = new JButton("Kembali");
    public JButton btnCari = new JButton("Cari");
    
    public JTable table;
    public ViewMahasiswa () {
        setTitle("Data Mahasiswa");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JPanel northPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Tabel Data Mahasiswa");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD,24));
        northPanel.add(titleLabel, BorderLayout.WEST);
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Cari"));
        tfSearch.setPreferredSize(new Dimension(200, 25));
        searchPanel.add(tfSearch);
        searchPanel.add(btnCari);
        
        northPanel.add(searchPanel, BorderLayout.EAST);
        String[] column = {
            "ID",
            "Nama",
            "NIM",
            "Angkatan"
        };
        tableModel = new DefaultTableModel(column, 0);
        table = new JTable(tableModel);
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20,10));
        southPanel.add(btnTambah);
        southPanel.add(btnEdit);
        southPanel.add(btnHapus);
        southPanel.add(btnBack);
        panel.add(northPanel, BorderLayout.NORTH);
        panel.add(southPanel, BorderLayout.SOUTH);
        add(panel);
        setVisible(true);
    }

}
