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
public class SuatChieu {
    private String maSuatChieu;
    private LocalTime gioBatDau;
    private LocalTime gioKetThuc;
    private LocalDate ngayChieu;
    private PhongChieu phChieu;
    private Phim phim;

    public String getMaSuatChieu() {
        return maSuatChieu;
    }

    public void setMaSuatChieu(String maSuatChieu) {
        this.maSuatChieu = maSuatChieu;
    }

    public LocalTime getGioBatDau() {
        return gioBatDau;
    }

    public void setGioBatDau(LocalTime gioBatDau) {
        this.gioBatDau = gioBatDau;
    }

    public LocalTime getGioKetThuc() {
        return gioKetThuc;
    }

    public void setGioKetThuc(LocalTime gioKetThuc) {
        this.gioKetThuc = gioKetThuc;
    }

    public LocalDate getNgayChieu() {
        return ngayChieu;
    }

    public void setNgayChieu(LocalDate ngayChieu) {
        this.ngayChieu = ngayChieu;
    }

    public PhongChieu getPhChieu() {
        return phChieu;
    }

    public void setPhChieu(PhongChieu phChieu) {
        this.phChieu = phChieu;
    }

    public Phim getPhim() {
        return phim;
    }

    public void setPhim(Phim phim) {
        this.phim = phim;
    }

    public SuatChieu(String maSuatChieu, LocalTime gioBatDau, LocalTime gioKetThuc, LocalDate ngayChieu, PhongChieu phChieu, Phim phim) {
        super();
        this.maSuatChieu = maSuatChieu;
        this.gioBatDau = gioBatDau;
        this.gioKetThuc = gioKetThuc;
        this.ngayChieu = ngayChieu;
        this.phChieu = phChieu;
        this.phim = phim;
    }

    public SuatChieu(String maSuatChieu) {
        super();
        this.maSuatChieu = maSuatChieu;
    }

    @Override
    public String toString() {
        return "SuatChieu{" + "maSuatChieu=" + maSuatChieu + ", gioBatDau=" + gioBatDau + ", gioKetThuc=" + gioKetThuc + ", ngayChieu=" + ngayChieu + ", phChieu=" + phChieu + ", phim=" + phim + '}';
    }
    
}
