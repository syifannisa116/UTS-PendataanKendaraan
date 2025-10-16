/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utspbo;

/**
 *
 * @author Lenovo
 */
public class Kendaraan {
    private String nomorPlat;
    private String merk;
    private int tahunProduksi;

    public Kendaraan(String nomorPlat, String merk, int tahunProduksi) {
        this.nomorPlat = nomorPlat;
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
    }

    public String getNomorPlat() {
        return nomorPlat;
    }

    public void setNomorPlat(String nomorPlat) {
        this.nomorPlat = nomorPlat;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public int getTahunProduksi() {
        return tahunProduksi;
    }

    public void setTahunProduksi(int tahunProduksi) {
        this.tahunProduksi = tahunProduksi;
    }

    // Method untuk menampilkan info kendaraan
    public void tampilkanInfo() {
        System.out.println("Nomor Plat     : " + nomorPlat);
        System.out.println("Merk           : " + merk);
        System.out.println("Tahun Produksi : " + tahunProduksi);
    }
}