/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import db.ConnectDB;
import entities.ChucVu;
import java.sql.Connection;
import java.sql.Date;
import java.util.ArrayList;
import entities.NhanVien;
import entities.TrangThaiNhanVien;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import components.Auto_Generate_MA;
/**
 *
 * @author Admin
 */
public class NhanVien_DAO {
    ArrayList<NhanVien> dsNhanVien;
    NhanVien nv;
	private Auto_Generate_MA  auto_maNhanVien;
    public NhanVien_DAO(){
        dsNhanVien = new ArrayList<NhanVien>();
    }
    public ArrayList<NhanVien> docTuBang(){
        try {
            Connection con = ConnectDB.getInstance().getConnection();
            String sql ="SELECT * FROM NhanVien";
            Statement statement = con.createStatement();
			// thic thi cau lenh sql tra vve doi tuong resultset.
            ResultSet rs = statement.executeQuery(sql);
			// duyet tren ket qua tra ve
            while (rs.next()) {
		String maNhanVien = rs.getString("MaNhanVien");
		String ten = rs.getString("TenNhanVien");
		String soccd = rs.getString("SoCCCD");
		String email = rs.getString("Email");
		String sodienthoai = rs.getString("SoDienThoai");
		ChucVu chucvu = rs.getString("ChucVu").equals("NHAN_VIEN")? ChucVu.NHAN_VIEN: ChucVu.QUAN_LY;
                boolean GioiTinh  = rs.getBoolean("GioiTinh");
                String matKhau = rs.getString("MatKhau");
                LocalDate ngayTao = rs.getDate("NgayTao").toLocalDate();
                TrangThaiNhanVien trangThai = rs.getString("TrangThai").equals("DANG_HOAT_DONG") ? TrangThaiNhanVien.DANG_HOAT_DONG: TrangThaiNhanVien.NGUNG_HOAT_DONG;
                NhanVien  nv = new NhanVien(maNhanVien,ten,soccd,sodienthoai,chucvu,matKhau,GioiTinh,ngayTao,trangThai,email);
                dsNhanVien.add(nv);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dsNhanVien;
	}
    public boolean  createNhanVien(NhanVien p) {
  	  Connection con = ConnectDB.getInstance().getConnection();
          auto_maNhanVien = new Auto_Generate_MA();
      String ma = auto_maNhanVien.generateMaNhanVien();
  	  PreparedStatement stmt = null;
  	  int n =0;
  	  try {
			stmt = con.prepareStatement("INSERT INTO NhanVien values (?,?,?,?,?,?,?,?,?,?)");
			stmt.setString(1, ma);
			stmt.setString(2, p.getTenNhanVien());
			stmt.setString(3, p.getSoCCCD());
			stmt.setString(4, p.getEmail());
			stmt.setString(5, p.getSoDienThoai());
			stmt.setString(6, p.getCvNhanVien().toString());
			stmt.setBoolean(7, p.isGioiTinh());
			stmt.setString(8, p.getMatKhau());
			stmt.setDate(9, Date.valueOf(p.getNgayTao()));
			stmt.setString(10, p.getTtNhanVien().toString());
                        n = stmt.executeUpdate();
      
            n = stmt.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
  	  return n >0;
    }
}

        
