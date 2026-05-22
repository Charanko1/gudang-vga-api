package com.latihan.demo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VgaRepository extends MongoRepository<VgaCard, String> {
    List<VgaCard> findBySeriContainingIgnoreCase(String kataKunci);
}