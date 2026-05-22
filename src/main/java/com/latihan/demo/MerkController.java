package com.latihan.demo;


import  org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/merk")
public class MerkController {

    @Autowired
    private MerkService merkService;

    @PostMapping
    public Merk tambahMerk(@Valid @RequestBody Merk merkBaru) {
        return merkService.tambahMerk(merkBaru);
    }

    @GetMapping
    public List<Merk> ambilSemuaMerk() {
        return merkService.ambilSemuaMerk();
    }
}
