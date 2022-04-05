package com.sd.solution.finaro.entity;

import com.sd.solution.finaro.converter.AttributeEncryptor;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "cardholders")
public class Cardholder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Convert(converter = AttributeEncryptor.class)
    private String name;

    @Column
    private String email;

}
