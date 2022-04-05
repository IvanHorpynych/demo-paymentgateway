package com.sd.solution.finaro.processor;

import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;

@UtilityClass
public class SanitizeUtils {

    @SneakyThrows
    public String maskString(String strText, int start, int end, char maskChar) {

        if (strText == null || strText.equals("")) {
            return "";
        }

        if (start < 0) {
            start = 0;
        }

        if (end > strText.length()) {
            end = strText.length();
        }

        if (start > end) {
            throw new Exception("End index cannot be greater than start index");
        }

        int maskLength = end - start;

        if (maskLength == 0) {
            return strText;
        }

        String sbMaskString = String.valueOf(maskChar).repeat(maskLength);

        return strText.substring(0, start)
                + sbMaskString
                + strText.substring(start + maskLength);
    }

}
