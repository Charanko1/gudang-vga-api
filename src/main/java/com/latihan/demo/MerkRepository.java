package com.latihan.demo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerkRepository extends MongoRepository<Merk, String> {
}
