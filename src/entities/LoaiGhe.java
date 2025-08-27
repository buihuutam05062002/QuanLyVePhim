/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Admin
 */
public class LoaiGhe {
    private String maLoaiGhe ;
    private String tenLoaiGhe;

    public String getMaLoaiGhe() {
        return maLoaiGhe;
    }

    public void setMaLoaiGhe(String maLoaiGhe) {
        this.maLoaiGhe = maLoaiGhe;
    }

    public String getTenLoaiGhe() {
        return tenLoaiGhe;
    }

    public void setTenLoaiGhe(String tenLoaiGhe) {
        this.tenLoaiGhe = tenLoaiGhe;
    }

    public LoaiGhe(String maLoaiGhe, String tenLoaiGhe) {
        super();
        this.maLoaiGhe = maLoaiGhe;
        this.tenLoaiGhe = tenLoaiGhe;
    }

    @Override
    public String toString() {
        return "LoaiGhe{" + "maLoaiGhe=" + maLoaiGhe + ", tenLoaiGhe=" + tenLoaiGhe + '}';
    }
    
}
