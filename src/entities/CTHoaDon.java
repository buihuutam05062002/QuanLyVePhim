/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Admin
 */
public class CTHoaDon {
    private HoaDon maHoaDon;
    private int soLuong ;
    private VeBan veBan;
    private double donGia;
    private double thanhTien;

    public HoaDon getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(HoaDon maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public VeBan getVeBan() {
        return veBan;
    }

    public void setVeBan(VeBan veBan) {
        this.veBan = veBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }

    public CTHoaDon(HoaDon maHoaDon, int soLuong, VeBan veBan, double donGia, double thanhTien) {
        super();
        this.maHoaDon = maHoaDon;
        this.soLuong = soLuong;
        this.veBan = veBan;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
    }

    public CTHoaDon(HoaDon maHoaDon, int soLuong, VeBan veBan, double donGia) {
        super();
        this.maHoaDon = maHoaDon;
        this.soLuong = soLuong;
        this.veBan = veBan;
        this.donGia = donGia;
    }
    
}
