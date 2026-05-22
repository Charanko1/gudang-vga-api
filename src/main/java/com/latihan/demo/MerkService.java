package com.latihan.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MerkService {

    @Autowired
    private MerkRepository merkRepository;

    public Merk tambahMerk(Merk merkBaru) {
        return merkRepository.save(merkBaru);
    }

    public List<Merk> ambilSemuaMerk() {
        return merkRepository.findAll();
    }
}
