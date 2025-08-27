/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Admin
 */
public class PhongChieu {
    private String maPhongChieu;
    private String tenPhongChieu;
    private int sucChua;
    private TrangThaiPhongChieu ttPhongChieu;

    public String getMaPhongChieu() {
        return maPhongChieu;
    }

    public void setMaPhongChieu(String maPhongChieu) {
        this.maPhongChieu = maPhongChieu;
    }

    public String getTenPhongChieu() {
        return tenPhongChieu;
    }

    public void setTenPhongChieu(String tenPhongChieu) {
        this.tenPhongChieu = tenPhongChieu;
    }

    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        this.sucChua = sucChua;
    }

    public TrangThaiPhongChieu getTtPhongChieu() {
        return ttPhongChieu;
    }

    public void setTtPhongChieu(TrangThaiPhongChieu ttPhongChieu) {
        this.ttPhongChieu = ttPhongChieu;
    }

    public PhongChieu(String maPhongChieu, String tenPhongChieu, int sucChua, TrangThaiPhongChieu ttPhongChieu) {
        super();
        this.maPhongChieu = maPhongChieu;
        this.tenPhongChieu = tenPhongChieu;
        this.sucChua = sucChua;
        this.ttPhongChieu = ttPhongChieu;
    }




    @Override
    public String toString() {
        return "PhongChieu{" + "maPhongChieu=" + maPhongChieu + ", tenPhongChieu=" + tenPhongChieu + ", sucChua=" + sucChua + ", ttPhongChieu=" + ttPhongChieu + '}';
    }

  
    
}
