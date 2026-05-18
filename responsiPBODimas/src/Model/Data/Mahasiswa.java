/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Data;

/**
 *
 * @author Lenovo
 */
public class Mahasiswa {
    private String nama;
    private String nim;
    private String angkatan;
    
    public Mahasiswa(){}
    
    public Mahasiswa(String nama, String nim, String angkatan) {
        this.nama = nama;
        this.nim = nim;
        this.angkatan = angkatan;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getNim() {
        return nim;
    }
    
    public void setNim(String nim) {
        this.nim = nim;
    }
    
    public String getAngkatan() {
        return angkatan;
    }
    
    public void setAngkatan(String angkatan) {
        this.angkatan = angkatan;
    }    
}
