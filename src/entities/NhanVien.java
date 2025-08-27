    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.time.LocalDate;

/**
 *
 * @author Admin
 */
public class NhanVien {
    private String maNhanVien;
    private String tenNhanVien;
    private String soCCCD;
    private String soDienThoai;
    private ChucVu cvNhanVien;
    private String matKhau;
    private boolean gioiTinh;
    private LocalDate ngayTao;
    private TrangThaiNhanVien ttNhanVien;
    private String email;

    public NhanVien(String maNhanVien, String tenNhanVien, String soCCCD, String soDienThoai, ChucVu cvNhanVien, String matKhau, boolean gioiTinh, LocalDate ngayTao, TrangThaiNhanVien ttNhanVien, String email) {
        super();
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.soCCCD = soCCCD;
        this.soDienThoai = soDienThoai;
        this.cvNhanVien = cvNhanVien;
        this.matKhau = matKhau;
        this.gioiTinh = gioiTinh;
        this.ngayTao = ngayTao;
        this.ttNhanVien = ttNhanVien;
        this.email = email;
    }

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }



    public TrangThaiNhanVien getTtNhanVien() {
        return ttNhanVien;
    }

    public void setTtNhanVien(TrangThaiNhanVien ttNhanVien) {
        this.ttNhanVien = ttNhanVien;
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public String getSoCCCD() {
        return soCCCD;
    }

    public void setSoCCCD(String soCCCD) {
        this.soCCCD = soCCCD;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public ChucVu getCvNhanVien() {
        return cvNhanVien;
    }

    public void setCvNhanVien(ChucVu cvNhanVien) {
        this.cvNhanVien = cvNhanVien;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public LocalDate getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(LocalDate ngayTao) {
        this.ngayTao = ngayTao;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }



    @Override
    public String toString() {
        return "NhanVien{" + "maNhanVien=" + maNhanVien + ", tenNhanVien=" + tenNhanVien + ", soCCCD=" + soCCCD + ", soDienThoai=" + soDienThoai + ", cvNhanVien=" + cvNhanVien + ", matKhau=" + matKhau + ", ngayTao=" + ngayTao + ", email=" + email + '}';
    }

	public NhanVien(String tenNhanVien, String soCCCD, String soDienThoai, ChucVu cvNhanVien, String matKhau,
			boolean gioiTinh, LocalDate ngayTao, TrangThaiNhanVien ttNhanVien, String email) {
		super();
		this.tenNhanVien = tenNhanVien;
		this.soCCCD = soCCCD;
		this.soDienThoai = soDienThoai;
		this.cvNhanVien = cvNhanVien;
		this.matKhau = matKhau;
		this.gioiTinh = gioiTinh;
		this.ngayTao = ngayTao;
		this.ttNhanVien = ttNhanVien;
		this.email = email;
	}
    
    
}
