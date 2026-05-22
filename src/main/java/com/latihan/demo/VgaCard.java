package com.latihan.demo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.mongodb.core.mapping.DBRef;

@Document(collection = "gudang_vga")
public class VgaCard {

    @Id
    private String id;

    @NotBlank (message = "lapor! Nama seri Vga Tidak Boleh Kosong!")
    private String seri;

    @NotNull(message = "VRAM wajib diisi!")
    @Min(value = 1, message = "Lapor! Kapasitas VRAM minimal 1 GB!")
    private int vram;

    @DBRef
    private Merk merk;

    public VgaCard() {
    }

    public VgaCard(String seri, int vram) {
        this.seri = seri;
        this.vram = vram;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSeri() {
        return seri;
    }

    public int getVram() {
        return vram;
    }

    public Merk getMerk() { return merk; }
    public void setMerk(Merk merk) {this.merk= merk;}
}
