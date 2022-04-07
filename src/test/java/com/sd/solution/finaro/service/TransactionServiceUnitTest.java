package com.sd.solution.finaro.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.entity.Transaction;
import com.sd.solution.finaro.exception.InvoiceNotFoundException;
import com.sd.solution.finaro.exception.NotUniqueInvoiceException;
import com.sd.solution.finaro.mapper.TransactionMapper;
import com.sd.solution.finaro.processor.TransactionProcessor;
import com.sd.solution.finaro.repository.CardRepository;
import com.sd.solution.finaro.repository.CardholderRepository;
import com.sd.solution.finaro.repository.TransactionRepository;
import com.sd.solution.finaro.testutils.TestTransaction;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

@ExtendWith(MockitoExtension.class)
class TransactionServiceUnitTest {

    @Mock
    private TransactionRepository transactionRepository;
    @Mock
    private CardRepository cardRepository;
    @Mock
    private CardholderRepository cardholderRepository;
    @Mock
    private TransactionMapper transactionMapper;

    @InjectMocks
    private TransactionService transactionService;

    @Test
    void persist_allNestedObjectNew_shouldCreateTransaction() {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();
        Transaction transaction = TestTransaction.getTransaction();

        when(transactionMapper.transactionDtoToTransaction(transactionDto)).thenReturn(transaction);
        when(transactionMapper.transactionToTransactionDto(transaction)).thenReturn(transactionDto);
        when(cardRepository.save(transaction.getCard())).thenReturn(transaction.getCard());
        when(cardholderRepository.save(transaction.getCardholder())).thenReturn(
                transaction.getCardholder());
        when(transactionRepository.save(transaction)).thenReturn(transaction);

        TransactionDto result = transactionService.persist(transactionDto);

        assertThat(result)
                .isNotNull()
                .isEqualTo(TransactionProcessor.sanitize(TestTransaction.getTransactionDto()));

        verify(transactionMapper).transactionDtoToTransaction(transactionDto);
        verify(transactionMapper).transactionToTransactionDto(transaction);
        verify(cardRepository).findByPan(transaction.getCard().getPan());
        verify(cardRepository).save(transaction.getCard());
        verify(cardholderRepository).findByNameAndAndEmail(transaction.getCardholder().getName(),
                transaction.getCardholder().getEmail());
        verify(cardholderRepository).save(transaction.getCardholder());
        verify(transactionRepository).save(transaction);
    }

    @Test
    void persist_allNestedObjectExist_shouldCreateTransaction() {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();
        Transaction transaction = TestTransaction.getTransaction();

        when(transactionMapper.transactionDtoToTransaction(transactionDto)).thenReturn(transaction);
        when(transactionMapper.transactionToTransactionDto(transaction)).thenReturn(transactionDto);
        when(cardRepository.findByPan(transaction.getCard().getPan())).thenReturn(
                Optional.of(transaction.getCard()));
        when(cardholderRepository.findByNameAndAndEmail(transaction.getCardholder().getName(),
                transaction.getCardholder().getEmail())).thenReturn(
                Optional.of(transaction.getCardholder()));
        when(transactionRepository.save(transaction)).thenReturn(transaction);

        TransactionDto result = transactionService.persist(transactionDto);

        assertThat(result)
                .isNotNull()
                .isEqualTo(TransactionProcessor.sanitize(TestTransaction.getTransactionDto()));

        verify(transactionMapper).transactionDtoToTransaction(transactionDto);
        verify(transactionMapper).transactionToTransactionDto(transaction);
        verify(cardRepository).findByPan(transaction.getCard().getPan());
        verify(cardRepository, never()).save(transaction.getCard());
        verify(cardholderRepository).findByNameAndAndEmail(transaction.getCardholder().getName(),
                transaction.getCardholder().getEmail());
        verify(cardholderRepository, never()).save(transaction.getCardholder());
        verify(transactionRepository).save(transaction);
    }

    @Test
    void persist_violationException_shouldThrowNotUniqueInvoice() {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();
        Transaction transaction = TestTransaction.getTransaction();

        when(transactionMapper.transactionDtoToTransaction(transactionDto)).thenReturn(transaction);
        when(cardRepository.findByPan(transaction.getCard().getPan())).thenReturn(
                Optional.of(transaction.getCard()));
        when(cardholderRepository.findByNameAndAndEmail(transaction.getCardholder().getName(),
                transaction.getCardholder().getEmail())).thenReturn(
                Optional.of(transaction.getCardholder()));
        when(transactionRepository.save(transaction)).thenThrow(
                new DataIntegrityViolationException("test"));

        NotUniqueInvoiceException result = assertThrows(NotUniqueInvoiceException.class, () -> {
            transactionService.persist(transactionDto);
        });

        assertThat(result.getInvoice()).isEqualTo(transaction.getInvoice());

        verify(transactionMapper).transactionDtoToTransaction(transactionDto);
        verify(transactionMapper, never()).transactionToTransactionDto(transaction);
        verify(cardRepository).findByPan(transaction.getCard().getPan());
        verify(cardRepository, never()).save(transaction.getCard());
        verify(cardholderRepository).findByNameAndAndEmail(transaction.getCardholder().getName(),
                transaction.getCardholder().getEmail());
        verify(cardholderRepository, never()).save(transaction.getCardholder());
        verify(transactionRepository).save(transaction);
    }

    @Test
    void retrieve_shouldReturnTransaction() {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();
        Transaction transaction = TestTransaction.getTransaction();

        when(transactionMapper.transactionToTransactionDto(transaction)).thenReturn(transactionDto);
        when(transactionRepository.findByInvoice(transaction.getInvoice())).thenReturn(
                Optional.of(transaction));

        TransactionDto result = transactionService.retrieve(transaction.getInvoice());

        assertThat(result)
                .isNotNull()
                .isEqualTo(TransactionProcessor.sanitize(TestTransaction.getTransactionDto()));

        verify(transactionMapper).transactionToTransactionDto(transaction);
        verify(transactionRepository).findByInvoice(transaction.getInvoice());
    }

    @Test
    void retrieve_transactionNotExist_shouldThrowInvoiceNotFound() {
        Transaction transaction = TestTransaction.getTransaction();

        when(transactionRepository.findByInvoice(transaction.getInvoice()))
                .thenReturn(Optional.empty());

        InvoiceNotFoundException result = assertThrows(InvoiceNotFoundException.class, () -> {
            transactionService.retrieve(transaction.getInvoice());
        });

        assertThat(result.getInvoice()).isEqualTo(transaction.getInvoice());

        verify(transactionMapper, never()).transactionToTransactionDto(transaction);
        verify(transactionRepository).findByInvoice(transaction.getInvoice());
    }

}
