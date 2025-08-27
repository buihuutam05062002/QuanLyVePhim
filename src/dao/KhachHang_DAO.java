package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.sql.*;
import entities.KhachHang;
import db.ConnectDB;
import components.*;

public class KhachHang_DAO {
        private Auto_Generate_MA auto_KhachHang;
	public KhachHang_DAO() {
		// TODO Auto-generated constructor stub
	}
	public ArrayList<KhachHang> getalltbNhanVien(){
		ArrayList<KhachHang> dskh = new ArrayList<KhachHang>();
		try {
                        Connection con = ConnectDB.getInstance().getConnection();
			String sql = "SELECT * FROM KhachHang";
			Statement statement= con.createStatement();
			//Thực thi câu lệnh SQL trả về đối tượng ResultSet
			ResultSet rs = statement.executeQuery(sql);
			//Duyệt trên kết quả trả về
			while (rs.next()) {
				String maKH = rs.getString("MaKhachHang");				
				String tenKH = rs.getString("TenKhachHang");
				String soDienThoai = rs.getString("SoDienThoai");
				boolean gioiTinh = rs.getBoolean("GioiTinh");
				LocalDate NgaySinh = rs.getDate("NgaySinh").toLocalDate();				
				KhachHang kh = new KhachHang(maKH, tenKH, soDienThoai, gioiTinh, NgaySinh);
				dskh.add(kh);				
				}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return dskh;
	}
      public boolean  createNhanVien(KhachHang p) {
  	  Connection con = ConnectDB.getInstance().getConnection();
          auto_KhachHang = new Auto_Generate_MA();
      String ma = auto_KhachHang.generateMaKhachHang();
  	  PreparedStatement stmt = null;
  	  int n =0;
  	  try {
			stmt = con.prepareStatement("INSERT INTO KhachHang values (?,?,?,?,?)");
			stmt.setString(1, ma);
			stmt.setString(2, p.getTenKhachHang());
			stmt.setString(3, p.getSoDienThoai());
			stmt.setBoolean(4, p.isGioiTinh());
			stmt.setDate(5,Date.valueOf( p.getNgaySinh()));
                        
                        n = stmt.executeUpdate();
      
            n = stmt.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
  	  return n >0;
    }
     
}
