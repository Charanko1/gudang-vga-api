package com.latihan.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class VgaService {

    @Autowired
    private VgaRepository vgaRepository;

    public Page<VgaCard> ambilSemuaVga(int page, int size) {
        Pageable aturanKargo = PageRequest.of(page, size);

        return vgaRepository.findAll(aturanKargo);
    }

    public VgaCard tambahVga(VgaCard vgaBaru) {
        return vgaRepository.save(vgaBaru);
    }

    public List<VgaCard> cariVga(String tipeVga) {
        return vgaRepository.findBySeriContainingIgnoreCase(tipeVga);
    }

    public String hapusVga(String idBarang) {
        if (vgaRepository.existsById(idBarang)) {
            vgaRepository.deleteById(idBarang);
            return "Lapor! Barang dengan ID " + idBarang + " telah sukses Dimusnahkan";
        } else {
            return "Peringatan ! Barang dengan ID " + idBarang + " tidak ditemukan";
        }
    }

    public VgaCard editVga(String idBarang, VgaCard dataBaru) {
        if (vgaRepository.existsById(idBarang)) {
            dataBaru.setId(idBarang);
            return vgaRepository.save(dataBaru);
        } else {
            return new VgaCard("Gagal Update: Barang dengan ID tersebut tidak ditemukan", 0);
        }
    }


}
