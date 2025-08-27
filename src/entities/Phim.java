package entities;

import java.time.LocalDate;
import java.util.Date;

public class Phim {
	private String maPhim;
	private String tenPhim;
	private int thoiLuong;
	private int gioiHanTuoi;
	private String nhaSanXuat;
	private String loaiPhim;
	private String tomTat;
	private String quocGia;
	private LocalDate ngayChieu;
	private TrangThaiPhim trangThai;

    public String getMaPhim() {
        return maPhim;
    }

    public void setMaPhim(String maPhim) {
        this.maPhim = maPhim;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }

    public int getGioiHanTuoi() {
        return gioiHanTuoi;
    }

    public void setGioiHanTuoi(int gioiHanTuoi) {
        this.gioiHanTuoi = gioiHanTuoi;
    }

    public String getNhaSanXuat() {
        return nhaSanXuat;
    }

    public void setNhaSanXuat(String nhaSanXuat) {
        this.nhaSanXuat = nhaSanXuat;
    }

    public String getLoaiPhim() {
        return loaiPhim;
    }

    public void setLoaiPhim(String loaiPhim) {
        this.loaiPhim = loaiPhim;
    }

    public String getTomTat() {
        return tomTat;
    }

    public void setTomTat(String tomTat) {
        this.tomTat = tomTat;
    }

    public String getQuocGia() {
        return quocGia;
    }

    public void setQuocGia(String quocGia) {
        this.quocGia = quocGia;
    }

    public LocalDate getNgayChieu() {
        return ngayChieu;
    }

    public void setNgayChieu(LocalDate ngayChieu) {
        this.ngayChieu = ngayChieu;
    }

    public TrangThaiPhim getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiPhim trangThai) {
        this.trangThai = trangThai;
    }

    public Phim(String maPhim, String tenPhim, int thoiLuong, int gioiHanTuoi, String nhaSanXuat, String loaiPhim, String tomTat, String quocGia, LocalDate ngayChieu, TrangThaiPhim trangThai) {
        super();
        this.maPhim = maPhim;
        this.tenPhim = tenPhim;
        this.thoiLuong = thoiLuong;
        this.gioiHanTuoi = gioiHanTuoi;
        this.nhaSanXuat = nhaSanXuat;
        this.loaiPhim = loaiPhim;
        this.tomTat = tomTat;
        this.quocGia = quocGia;
        this.ngayChieu = ngayChieu;
        this.trangThai = trangThai;
    }

    public Phim(String tenPhim, int thoiLuong, int gioiHanTuoi, String nhaSanXuat, String loaiPhim, String tomTat, String quocGia, LocalDate ngayChieu, TrangThaiPhim trangThai) {
        super();
        this.tenPhim = tenPhim;
        this.thoiLuong = thoiLuong;
        this.gioiHanTuoi = gioiHanTuoi;
        this.nhaSanXuat = nhaSanXuat;
        this.loaiPhim = loaiPhim;
        this.tomTat = tomTat;
        this.quocGia = quocGia;
        this.ngayChieu = ngayChieu;
        this.trangThai = trangThai;
    }

	
	
	
}
