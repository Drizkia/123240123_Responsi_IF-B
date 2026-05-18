/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Lenovo
 */
//import Model.Connector;
import View.*;
import Controller.*;

public class MainApp {
    public static void main(String[] args) {
////        Connector.connect();
            String Username = "Asep";
               ViewMenu view = new ViewMenu(Username);
               new ControllerMenu(view);               

//        ViewLogin view = new ViewLogin();
//        new ControllerLogin(view);
    }
}
