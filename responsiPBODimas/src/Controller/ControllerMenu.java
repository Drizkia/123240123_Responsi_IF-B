/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import View.*;

import java.awt.event.*;
/**
 *
 * @author Lenovo
 */
public class ControllerMenu {
   public ControllerMenu(ViewMenu view) {
       view.btnMahasiswa.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent e) {
               System.out.println("Mahasiswa");
               ViewMahasiswa viewMahasiswa = new ViewMahasiswa();
//               new ControllerMahasiswa(viewMahasiswa);
           }
       });
       
       view.btnDosen.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent e) {
               System.out.println("Dosen");
               ViewDosen viewDosen = new ViewDosen();
//               new ControllerDosen(viewDosen);               
           }
       });
       
       view.btnDosen.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent e) {
               ViewLogin viewLogin = new ViewLogin();
               new ControllerLogin(viewLogin);               
           }
       });
   } 
}
