/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utspbo;

/**
 *
 * @author Lenovo
 */
public class Motor extends Kendaraan {
    private boolean memilikiBox;

    public Motor(boolean memilikiBox, String nomorPlat, String merk, int tahunProduksi) {
        super(nomorPlat, merk, tahunProduksi);
        this.memilikiBox = memilikiBox;
    }

    public boolean isMemilikiBox() {
        return memilikiBox;
    }

    public void setMemilikiBox(boolean memilikiBox) {
        this.memilikiBox = memilikiBox;
    }
    
    // Override method tampilkanInfo()
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Memiliki Box   : " + (memilikiBox ? "Ya" : "Tidak"));
        System.out.println("----------------------------------");
    }
}