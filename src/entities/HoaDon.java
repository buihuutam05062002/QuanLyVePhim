/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Admin
 */
public class HoaDon {
    private String maHoaDon;
    private LocalDate ngayBan;
    private NhanVien nhanVien;
    private int thue;
    private LocalTime gioKhoiTao;
    private KhachHang khachHang;

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public LocalDate getNgayBan() {
        return ngayBan;
    }

    public void setNgayBan(LocalDate ngayBan) {
        this.ngayBan = ngayBan;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public int getThue() {
        return thue;
    }

    public void setThue(int thue) {
        this.thue = thue;
    }

    public LocalTime getGioKhoiTao() {
        return gioKhoiTao;
    }

    public void setGioKhoiTao(LocalTime gioKhoiTao) {
        this.gioKhoiTao = gioKhoiTao;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public HoaDon(String maHoaDon, LocalDate ngayBan, NhanVien nhanVien, int thue, LocalTime gioKhoiTao, KhachHang khachHang) {
        super();
        this.maHoaDon = maHoaDon;
        this.ngayBan = ngayBan;
        this.nhanVien = nhanVien;
        this.thue = thue;
        this.gioKhoiTao = gioKhoiTao;
        this.khachHang = khachHang;
    }
    
}

