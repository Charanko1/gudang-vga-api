package com.latihan.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    @Autowired
    private VgaService vgaService;

    @GetMapping("/")
    public String sapaanMarkas() {
        return "Lapor ! Servevr milk Muhammad Ridwan Aziz aktif!";
    }

    @GetMapping("/vga")
    public Page<VgaCard> ambilSemuaVga (
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size
    ) {
        return vgaService.ambilSemuaVga(page, size);
    }

    @PostMapping("/vga")
    public VgaCard tambahVga(@Valid @RequestBody VgaCard vgaBaru) {
        return vgaService.tambahVga(vgaBaru);
    }

    @GetMapping("/vga/{tipeVga}")
    public List<VgaCard> cariVga(@PathVariable String tipeVga) {
        return vgaService.cariVga(tipeVga);
    }

    @DeleteMapping("/vga/{idBarang}")
    public String hapusBarang(@PathVariable String idBarang) {
        return vgaService.hapusVga(idBarang);
    }

    @PutMapping("/vga/{idBarang}")
    public VgaCard editVga(@PathVariable String idBarang,@Valid @RequestBody VgaCard dataBaru) {
        return vgaService.editVga(idBarang, dataBaru);
    }
}