package com.sd.solution.finaro.utils;

public class PCIRestrictionUtils {

    public static String maskString(String strText, int start, int end, char maskChar)
            throws Exception {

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
