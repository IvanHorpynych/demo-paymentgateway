package com.sd.solution.finaro.entity;

import java.math.BigDecimal;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(unique = true)
    private Long invoice;

    @Column
    private BigDecimal amount;

    @Column
    private String currency;

    @ManyToOne
    @JoinColumn(name = "FK_cardholder_id", referencedColumnName = "id")
    private Cardholder cardholder;

    @ManyToOne
    @JoinColumn(name = "FK_card_id", referencedColumnName = "id")
    private Card card;

}
