/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenperpustakaan;

/**
 *
 * @author Sani Rahmatani
 */

public class BukuNonFiksi extends Buku {
    // Atribut spesifik (minimal 3 atribut total)
    private String bidangIlmu;
    
    // Constructor
    public BukuNonFiksi(String judul, String penulis, int tahunTerbit, String bidangIlmu) {
        // Memanggil constructor Superclass
        super(judul, penulis, tahunTerbit);
        this.bidangIlmu = bidangIlmu;
    }
    
    // Getter/Setter spesifik
    public String getBidangIlmu() {
        return bidangIlmu;
    }

    public void setBidangIlmu(String bidangIlmu) {
        this.bidangIlmu = bidangIlmu;
    }
    
    // Override method dari Superclass
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // Memanggil method dari Superclass
        System.out.println("  Bidang Ilmu: " + bidangIlmu);
        System.out.println("  Kategori: Non-Fiksi");
    }
    
    // Method Tambahan
    @Override
    public String getJenisBuku() {
        return "Non-Fiksi";
    }
}
