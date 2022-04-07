package com.sd.solution.finaro.entity;

import com.sd.solution.finaro.converter.EncryptAttributeConverter;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Convert(converter = EncryptAttributeConverter.class)
    private String pan;

    @Convert(converter = EncryptAttributeConverter.class)
    private String expiry;

    @Transient
    private String cvv;

}
