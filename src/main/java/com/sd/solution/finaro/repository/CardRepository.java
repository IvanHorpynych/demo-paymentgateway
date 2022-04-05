package com.sd.solution.finaro.repository;

import com.sd.solution.finaro.entity.Card;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends CrudRepository<Card, Long> {

    Optional<Card> findByPan(String pan);

}
