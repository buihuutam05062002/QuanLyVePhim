/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import db.ConnectDB;
import entities.Phim;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import entities.TrangThaiPhim;
import java.time.LocalDate;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import components.Auto_Generate_MA;
/**
 *
 * @author Admin
 */
public class Phim_DAO {
    private ArrayList<Phim> danhSachPhim;
    private Auto_Generate_MA Sinh_MA = new Auto_Generate_MA();
    public Phim_DAO() {
        danhSachPhim = new ArrayList<Phim>();
    }
//     public ArrayList<Phim> layDanhSachPhim()  {
//         try {
//            Connection con = ConnectDB.getInstance().getConnection();
//            String sql = "SELECT * FROM Phim";
//            Statement statement = con.createStatement();
//			// thic thi cau lenh sql tra vve doi tuong resultset.
//            ResultSet resultSet = statement.executeQuery(sql);
//			// duyet tren ket qua tra ve
//            while (resultSet.next()) {
//            	String maPhim = resultSet.getString("MaPhim");
//                String tenPhim = resultSet.getString("TenPhim");
//                int thoiLuong = resultSet.getInt("ThoiLuong");
//                int gioiHanTuoi = resultSet.getInt("DoTuoi");
//                String nhaSanXuat = resultSet.getString("NhaSanXuat");
//                String loaiPhim = resultSet.getString("LoaiPhim");
//                String tomTat = resultSet.getString("TomTat");
//                String quocGia = resultSet.getString("QuocGia");
//                LocalDate ngayChieu = resultSet.getDate("NgayCongChieu").toLocalDate();
//                TrangThaiPhim ttPhim = resultSet.getString("TrangThai").equals("DUOC_CHIEU") ? TrangThaiPhim.DUOC_CHIEU : TrangThaiPhim.NGUNG_CHIEU;
//                Phim pH = new Phim(maPhim, tenPhim, thoiLuong, gioiHanTuoi, nhaSanXuat, loaiPhim, tomTat, quocGia, ngayChieu, ttPhim);
//                danhSachPhim.add(pH);
//         } catch (Exception e) {
//                 e.printStackTrace();
//         }
//        
//        return danhSachPhim;
//    }
//}

          public ArrayList<Phim> docTuBang(){
        try {
           Connection con = ConnectDB.getInstance().getConnection();
            String sql ="SELECT * FROM Phim";
            Statement statement = con.createStatement();
			// thic thi cau lenh sql tra vve doi tuong resultset.
            ResultSet rs = statement.executeQuery(sql);
			// duyet tren ket qua tra ve
            while (rs.next()) {
                String maPhim = rs.getString("MaPhim");
                String tenPhim = rs.getString("TenPhim");
                int thoiLuong = rs.getInt("ThoiLuong");
                int gioiHanTuoi = rs.getInt("DoTuoi");
                String nhaSanXuat = rs.getString("NhaSanXuat");
                String loaiPhim = rs.getString("LoaiPhim");
                String tomTat = rs.getString("TomTat");
                String quocGia = rs.getString("QuocGia");
                LocalDate ngayChieu = rs.getDate("NgayCongChieu").toLocalDate();
                TrangThaiPhim ttPhim = rs.getString("TrangThai").equals("DUOC_CHIEU") ? TrangThaiPhim.DUOC_CHIEU : TrangThaiPhim.NGUNG_CHIEU;  
                Phim pH = new Phim(maPhim, tenPhim, thoiLuong, gioiHanTuoi, nhaSanXuat, loaiPhim, tomTat, quocGia, ngayChieu, ttPhim);
                danhSachPhim.add(pH);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return danhSachPhim;
	}
          public boolean  createPhim(Phim p) {
        	  Connection con = ConnectDB.getInstance().getConnection();
                  String ma = Sinh_MA.generateMaPhim();
        	  PreparedStatement stmt = null;
        	  int n =0;
        	  try {
				stmt = con.prepareStatement("INSERT INTO Phim values (?,?,?,?,?,?,?,?,?,?)");
				stmt.setString(1, ma);
				stmt.setString(2, p.getTenPhim());
				stmt.setInt(3, p.getThoiLuong());
				stmt.setInt(4, p.getGioiHanTuoi());
				stmt.setString(5, p.getNhaSanXuat());
				stmt.setString(6, p.getLoaiPhim());
				stmt.setString(7, p.getTomTat());
				stmt.setString(8, p.getQuocGia());
				stmt.setDate(9, Date.valueOf(p.getNgayChieu()));
				stmt.setString(10, p.getTrangThai().toString());
                                n = stmt.executeUpdate();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
        	  return n >0;
          }
          
}

      
