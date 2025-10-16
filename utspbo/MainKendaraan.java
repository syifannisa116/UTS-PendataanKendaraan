/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package utspbo;

/**
 *
 * @author Lenovo
 */
public class MainKendaraan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Mobil mobil1 = new Mobil(4, "Solar", "S 1111 FA", "Mitsubishi Pajero", 2015);
        Motor motor1 = new Motor(true, "M 3145 FA", "Yamaha PCX", 2018);

        System.out.println("=== DATA KENDARAAN ===");
        System.out.println("\n>> Data Mobil");
        mobil1.tampilkanInfo();

        System.out.println(">> Data Motor");
        motor1.tampilkanInfo();
    }
}

