package com.example.framework.utils;

public class PriceUtils {
    public static double parsePrice(String text) {
        // remove non digits except dot
        String digits = text.replaceAll("[^0-9.]", "");
        if (digits.isEmpty()) return Double.MAX_VALUE;
        return Double.parseDouble(digits);
    }
}
