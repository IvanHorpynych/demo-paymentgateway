package com.sd.solution.finaro.converter;

import static org.assertj.core.api.Assertions.assertThat;

import javax.persistence.AttributeConverter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EncryptAttributeConverterUnitTest {

    private static final String TEST_ATTRIBUTE = "TEST_ATTRIBUTE_123";
    private static final String SECRET = "secret-key-12345";

    AttributeConverter<String, String> converter;

    @BeforeEach
    void init() {
        converter = new EncryptAttributeConverter(SECRET);
    }

    @Test
    void doEncryptDecryptIsWorkingCorrectly() {
        String encryptedString = converter.convertToDatabaseColumn(TEST_ATTRIBUTE);

        String actual = converter.convertToEntityAttribute(encryptedString);

        assertThat(actual).isEqualTo(TEST_ATTRIBUTE);
    }

}