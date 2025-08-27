/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Admin
 */
public class GheNgoi {
    private String maGhe;
    private String viTri;
    private boolean daChon;
    private LoaiGhe loaiGhe;
    private PhongChieu pChieu;

    public String getMaGhe() {
        return maGhe;
    }

    public void setMaGhe(String maGhe) {
        this.maGhe = maGhe;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    public boolean isDaChon() {
        return daChon;
    }

    public void setDaChon(boolean daChon) {
        this.daChon = daChon;
    }

    public LoaiGhe getLoaiGhe() {
        return loaiGhe;
    }

    public void setLoaiGhe(LoaiGhe loaiGhe) {
        this.loaiGhe = loaiGhe;
    }

    public GheNgoi(String maGhe, String viTri, boolean daChon, LoaiGhe loaiGhe, PhongChieu pChieu) {
        super();
        this.maGhe = maGhe;
        this.viTri = viTri;
        this.daChon = daChon;
        this.loaiGhe = loaiGhe;
        this.pChieu = pChieu;
    }

    @Override
    public String toString() {
        return "GheNgoi{" + "maGhe=" + maGhe + ", viTri=" + viTri + ", daChon=" + daChon + ", loaiGhe=" + loaiGhe + ", pChieu=" + pChieu + '}';
    }


    
}
