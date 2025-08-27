/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package components;
import java.sql.PreparedStatement;

import db.ConnectDB;
import java.sql.*;
import javax.naming.spi.DirStateFactory;

/**
 *
 * @author Admin
 */
public class Auto_Generate_MA {
    
    
    
   public String generateMaPhim() {
    Connection con = ConnectDB.getInstance().getConnection();
    String query = "SELECT MAX(MaPhim) AS maxMaPhim FROM Phim";
    String maPhim = "";
    try (PreparedStatement stmt = con.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
            String maxMaPhim = rs.getString("maxMaPhim");
            if (maxMaPhim != null) {
                int nextNumber = Integer.parseInt(maxMaPhim.substring(2)) + 1;
                String formattedNumber = String.format("%06d", nextNumber);
                maPhim = "MP" + formattedNumber;
            } else {
                maPhim = "MP000001";
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return maPhim;
}
     public String generateMaKhachHang() {
    Connection con = ConnectDB.getInstance().getConnection();
    String query = "SELECT MAX(MaKhachHang) AS maxMaPhim FROM KhachHang";
    String maPhim = "";
    try (PreparedStatement stmt = con.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
            String maxMaPhim = rs.getString("maxMaPhim");
            if (maxMaPhim != null) {
                int nextNumber = Integer.parseInt(maxMaPhim.substring(2)) + 1;
                String formattedNumber = String.format("%06d", nextNumber);
                maPhim = "KH" + formattedNumber;
            } else {
                maPhim = "KH000001";
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return maPhim;
}
    public String generateMaNhanVien() {
    Connection con = ConnectDB.getInstance().getConnection();
    String query = "SELECT MAX(MaNhanVien) AS maxMaNhanVien FROM NhanVien";
    String maNV = "";
    try (PreparedStatement stmt = con.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
            String maxMaPhim = rs.getString("maxMaNhanVien");
            if (maxMaPhim != null) {
                int nextNumber = Integer.parseInt(maxMaPhim.substring(2)) + 1;
                String formattedNumber = String.format("%06d", nextNumber);
                maNV = "NV" + formattedNumber;
            } else {
                maNV = "NV000001";
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return maNV;
}
    public String generateMaPhongChieu() {
    Connection con = ConnectDB.getInstance().getConnection();
    String query = "SELECT MAX(MaPhongChieu) AS maxMaPhim FROM PhongChieu";
    String maPhim = "";
    try (PreparedStatement stmt = con.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
            String maxMaPhim = rs.getString("maxMaPhim");
            if (maxMaPhim != null) {
                int nextNumber = Integer.parseInt(maxMaPhim.substring(2)) + 1;
                String formattedNumber = String.format("%03d", nextNumber);
                maPhim = "PC" + formattedNumber;
            } else {
                maPhim = "PC001";
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return maPhim;
}
}
