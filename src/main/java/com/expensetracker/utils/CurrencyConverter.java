package com.expensetracker.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/**
 * Simple currency converter utility
 * In production, you'd fetch rates from an API like exchangerate-api.com
 */
public class CurrencyConverter {
    
    // Static exchange rates (in production, fetch from API)
    private static final Map<String, BigDecimal> RATES_TO_INR = new HashMap<>();
    
    static {
        RATES_TO_INR.put("USD", new BigDecimal("85.00")); // 1 USD = 85 INR
        RATES_TO_INR.put("EUR", new BigDecimal("92.00")); // 1 EUR = 92 INR
        RATES_TO_INR.put("GBP", new BigDecimal("105.00")); // 1 GBP = 105 INR
        RATES_TO_INR.put("INR", new BigDecimal("1.00"));   // 1 INR = 1 INR
    }
    
    /**
     * Convert amount to INR
     */
    public static BigDecimal convertToINR(BigDecimal amount, String fromCurrency) {
        BigDecimal rate = RATES_TO_INR.get(fromCurrency.toUpperCase());
        if (rate == null) {
            throw new IllegalArgumentException("Unsupported currency: " + fromCurrency);
        }
        return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
    
    /**
     * Get exchange rate for a currency to INR
     */
    public static BigDecimal getExchangeRate(String currency) {
        return RATES_TO_INR.get(currency.toUpperCase());
    }
    
    /**
     * Format currency display
     */
    public static String formatCurrency(BigDecimal amount, String currency) {
        switch (currency.toUpperCase()) {
            case "USD": return "$" + amount;
            case "EUR": return "€" + amount;
            case "GBP": return "£" + amount;
            case "INR": return "₹" + amount;
            default: return amount + " " + currency;
        }
    }
    
    /**
     * Example usage
     */
    public static void main(String[] args) {
        BigDecimal usdAmount = new BigDecimal("10.00");
        BigDecimal inrAmount = convertToINR(usdAmount, "USD");
        
        System.out.println("Original: " + formatCurrency(usdAmount, "USD"));
        System.out.println("Converted: " + formatCurrency(inrAmount, "INR"));
        System.out.println("Rate: 1 USD = " + getExchangeRate("USD") + " INR");
    }
}