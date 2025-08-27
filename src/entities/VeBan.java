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
public class VeBan {
    private String maVeBan;
    private LocalDate ngayBan;
    private GheNgoi ghNgoi;
    private SuatChieu suatChieu;
    private LoaiVe loaiVe;

    public String getMaVeBan() {
        return maVeBan;
    }

    public void setMaVeBan(String maVeBan) {
        this.maVeBan = maVeBan;
    }

    public LocalDate getNgayBan() {
        return ngayBan;
    }

    public void setNgayBan(LocalDate ngayBan) {
        this.ngayBan = ngayBan;
    }

    public GheNgoi getGhNgoi() {
        return ghNgoi;
    }

    public void setGhNgoi(GheNgoi ghNgoi) {
        this.ghNgoi = ghNgoi;
    }

    public SuatChieu getSuatChieu() {
        return suatChieu;
    }

    public void setSuatChieu(SuatChieu suatChieu) {
        this.suatChieu = suatChieu;
    }

    public LoaiVe getLoaiVe() {
        return loaiVe;
    }

    public void setLoaiVe(LoaiVe loaiVe) {
        this.loaiVe = loaiVe;
    }

    public VeBan(String maVeBan, LocalDate ngayBan, GheNgoi ghNgoi, SuatChieu suatChieu, LoaiVe loaiVe) {
        
        super();
        this.maVeBan = maVeBan;
        this.ngayBan = ngayBan;
        this.ghNgoi = ghNgoi;
        this.suatChieu = suatChieu;
        this.loaiVe = loaiVe;
    }

    @Override
    public String toString() {
        return "VeBan{" + "maVeBan=" + maVeBan + ", ngayBan=" + ngayBan + ", ghNgoi=" + ghNgoi + ", suatChieu=" + suatChieu + ", loaiVe=" + loaiVe + '}';
    }
    
}
