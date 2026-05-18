/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Data;

/**
 *
 * @author Lenovo
 */
public class Dosen {
    private String nama;
    private String nidn;
    
    public Dosen(){}
    
    public Dosen(String nama, String nidn) {
        this.nama = nama;
        this.nidn = nidn;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setName(String nama) {
        this.nama = nama;
    }
    
    public String getNidn() {
        return nidn;
    }
    
    public void setNidn(String nidn) {
        this.nidn = nidn;
    }
}
