package com.sd.solution.finaro.repository;

import com.sd.solution.finaro.entity.Transaction;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends CrudRepository<Transaction, Long> {

    Optional<Transaction> findByInvoice(Long invoice);

}
