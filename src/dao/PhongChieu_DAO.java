/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import db.ConnectDB;
import java.sql.Connection;
import java.util.ArrayList;
import entities.PhongChieu;
import entities.TrangThaiPhongChieu;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import components.*;
/**
 *
 * @author Admin
 */
public class PhongChieu_DAO {
      ArrayList<PhongChieu> dsPhongChieu;
    PhongChieu pc;
    private  Auto_Generate_MA auto;
    public PhongChieu_DAO(){
        dsPhongChieu = new ArrayList<PhongChieu>();
        auto = new Auto_Generate_MA();
    }
     public ArrayList<PhongChieu> docTuBang(){
        try {
           Connection con = ConnectDB.getInstance().getConnection();
            String sql ="SELECT * FROM PhongChieu";
            Statement statement = con.createStatement();
			// thic thi cau lenh sql tra vve doi tuong resultset.
            ResultSet rs = statement.executeQuery(sql);
			// duyet tren ket qua tra ve
            while (rs.next()) {
                    String ma = rs.getString("MaPhongChieu");
                    String ten = rs.getString("TenPhongChieu");
                    int succhua = Integer.parseInt(rs.getString("SucChua"));
                    TrangThaiPhongChieu ttPhongChieu = rs.getString("TrangThai").equals("DANG_HOAT_DONG")?  TrangThaiPhongChieu.DANG_HOAT_DONG:TrangThaiPhongChieu.NGUNG_HOAT_DONG;
                    PhongChieu pChieu = new PhongChieu(ma, ten, succhua, ttPhongChieu);
                    dsPhongChieu.add(pChieu);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dsPhongChieu;
	}
      public boolean  createNhanVien(PhongChieu p) {
  	  Connection con = ConnectDB.getInstance().getConnection();
          auto = new Auto_Generate_MA();
      String ma = auto.generateMaPhongChieu();
  	  PreparedStatement stmt = null;
  	  int n =0;
  	  try {
			stmt = con.prepareStatement("INSERT INTO PhongChieu values (?,?,?,?)");
			stmt.setString(1, ma);
			stmt.setString(2, p.getTenPhongChieu());
			stmt.setInt(3, p.getSucChua());
			stmt.setString(4, p.getTtPhongChieu().toString());
                        
                        n = stmt.executeUpdate();
      
            n = stmt.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
  	  return n >0;
    }
     
}
