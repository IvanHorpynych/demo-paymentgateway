package com.sd.solution.finaro.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.exception.InvoiceNotFoundException;
import com.sd.solution.finaro.exception.NotUniqueInvoiceException;
import com.sd.solution.finaro.service.TransactionService;
import com.sd.solution.finaro.testutils.TestTransaction;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@WebMvcTest(controllers = PaymentController.class)
class PaymentControllerUnitTest {

    private static final String API_PAYMENT = "/api/payment/";

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @MockBean
    private TransactionService transactionService;

    @Test
    void payment_invalidContent_shouldReturnBadRequest() throws Exception {
        MvcResult mvcResult = mockMvc.perform(
                        MockMvcRequestBuilders.post(API_PAYMENT)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"invoice\":null \"test\":\"test\"}")
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn();

        verify(transactionService, never()).persist(any(TransactionDto.class));
        assertThat(mvcResult.getResponse().getStatus())
                .isEqualTo(HttpStatus.BAD_REQUEST.value());
    }

    @Test
    void payment_whenNewInvoiceSend_shouldPersistCorrect() throws Exception {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();

        when(transactionService.persist(transactionDto)).thenReturn(transactionDto);

        MvcResult mvcResult = mockMvc.perform(
                        MockMvcRequestBuilders.post(API_PAYMENT)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(transactionDto))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        verify(transactionService).persist(transactionDto);

        String expected = mvcResult.getResponse().getContentAsString(StandardCharsets.UTF_8);
        assertThat(expected).isEqualTo("{\"approved\":true}");
    }

    @Test
    void payment_whenInvoiceNotUnique_shouldReturnError() throws Exception {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();

        when(transactionService.persist(transactionDto)).thenThrow(
                new NotUniqueInvoiceException(transactionDto.getInvoice()));

        MvcResult mvcResult = mockMvc.perform(
                        MockMvcRequestBuilders.post(API_PAYMENT)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(transactionDto))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn();

        verify(transactionService).persist(transactionDto);

        String expected = mvcResult.getResponse().getContentAsString(StandardCharsets.UTF_8);
        assertThat(expected).isEqualTo(
                "{\"approved\":false,\"errors\":{\"invoice\":\"Not unique invoice: 1\"}}");
    }

    @Test
    void payment_whenInvoiceExist_shouldReturnTransaction() throws Exception {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();

        when(transactionService.retrieve(transactionDto.getInvoice())).thenReturn(transactionDto);

        MvcResult mvcResult = mockMvc.perform(
                        MockMvcRequestBuilders.get(API_PAYMENT + transactionDto.getInvoice())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(transactionDto))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        verify(transactionService).retrieve(transactionDto.getInvoice());

        String expected = mvcResult.getResponse().getContentAsString(StandardCharsets.UTF_8);
        assertThat(expected).isEqualTo(objectMapper.writeValueAsString(transactionDto));
    }

    @Test
    void payment_whenInvoiceNotExist_shouldReturnError() throws Exception {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();

        when(transactionService.retrieve(transactionDto.getInvoice())).thenThrow(
                new InvoiceNotFoundException(transactionDto.getInvoice()));

        MvcResult mvcResult = mockMvc.perform(
                        MockMvcRequestBuilders.get(API_PAYMENT + transactionDto.getInvoice())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(transactionDto))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn();

        verify(transactionService).retrieve(transactionDto.getInvoice());

        String expected = mvcResult.getResponse().getContentAsString(StandardCharsets.UTF_8);
        assertThat(expected).isEqualTo("{\"invoice\":\"Invoice not found: 1\"}");
    }

}
