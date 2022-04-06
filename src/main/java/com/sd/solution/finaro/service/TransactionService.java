package com.sd.solution.finaro.service;

import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.entity.Card;
import com.sd.solution.finaro.entity.Cardholder;
import com.sd.solution.finaro.entity.Transaction;
import com.sd.solution.finaro.exception.InvoiceNotFoundException;
import com.sd.solution.finaro.exception.NotUniqueInvoiceException;
import com.sd.solution.finaro.mapper.TransactionMapper;
import com.sd.solution.finaro.processor.TransactionProcessor;
import com.sd.solution.finaro.repository.CardRepository;
import com.sd.solution.finaro.repository.CardholderRepository;
import com.sd.solution.finaro.repository.TransactionRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionMapper mapper;
    private final TransactionRepository transactionRepository;
    private final CardholderRepository cardholderRepository;
    private final CardRepository cardRepository;

    public TransactionDto persistTransaction(TransactionDto transactionDto) {
        Transaction transaction = mapper.transactionDtoToTransaction(transactionDto);
        refreshNestedObjects(transaction);

        try {
            return convertAndSanitizeTransaction(transactionRepository.save(transaction));
        } catch (DataIntegrityViolationException e) {
            throw new NotUniqueInvoiceException(transaction.getInvoice());
        }
    }

    public TransactionDto getTransaction(Long invoice) {
        Optional<Transaction> transactionOpt = transactionRepository.findByInvoice(invoice);
        if (transactionOpt.isPresent()) {
            return convertAndSanitizeTransaction(transactionRepository.save(transactionOpt.get()));
        }
        throw new InvoiceNotFoundException(invoice);
    }

    private TransactionDto convertAndSanitizeTransaction(Transaction transaction) {
        TransactionDto result = mapper.transactionToTransactionDto(transaction);
        return TransactionProcessor.sanitize(result);
    }

    private void refreshNestedObjects(Transaction transaction) {
        transaction.setCard(getOrSaveCard(transaction.getCard()));
        transaction.setCardholder(getOrSaveCardholder(transaction.getCardholder()));
    }

    private Card getOrSaveCard(Card card) {
        Optional<Card> cardOpt = cardRepository.findByPan(card.getPan());
        return cardOpt.orElseGet(() -> cardRepository.save(card));
    }

    private Cardholder getOrSaveCardholder(Cardholder cardholder) {
        Optional<Cardholder> cardholderOpt = cardholderRepository.findByNameAndAndEmail(
                cardholder.getName(), cardholder.getEmail());
        return cardholderOpt.orElseGet(() -> cardholderRepository.save(cardholder));
    }

}
