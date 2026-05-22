package com.latihan.demo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

@Document(collection = "gudang_merk")
public class Merk {

    @Id
    private String id;

    @NotBlank(message = "Nama merk wajib diisi!")
    private String namaMerk;

    private String negaraAsal;

    public Merk() {}

    public String getId() {return id;}
    public void setId(String id) {this.id = id;}

    public String getNamaMerk() { return namaMerk;}
    public void setNamaMerk(String namaMerk) {this.namaMerk = namaMerk;}

    public String getNegaraAsal() { return negaraAsal;}
    public void setNegaraAsal(String negaraAsal) {this.negaraAsal = negaraAsal;}
}
