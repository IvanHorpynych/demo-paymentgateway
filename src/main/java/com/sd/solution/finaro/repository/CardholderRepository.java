package com.sd.solution.finaro.repository;

import com.sd.solution.finaro.entity.Cardholder;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardholderRepository extends CrudRepository<Cardholder, Long> {

    Optional<Cardholder> findByNameAndAndEmail(String name, String email);

}
