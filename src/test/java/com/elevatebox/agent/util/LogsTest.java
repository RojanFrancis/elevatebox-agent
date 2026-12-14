package com.elevatebox.agent.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class LogsTest {

    @Test
    void keepsOnlyTheLastFourDigitsOfAnE164Number() {
        assertEquals("*********3210", Logs.maskPhone("+919876543210"));
    }

    @Test
    void maskedValueKeepsTheOriginalLength() {
        String phone = "+14155550123";
        assertEquals(phone.length(), Logs.maskPhone(phone).length());
    }

    @Test
    void neverLeaksTheCountryCodeOrLeadingDigits() {
        String masked = Logs.maskPhone("+919876543210");
        assertFalse(masked.contains("+91"));
        assertFalse(masked.contains("98765"));
    }

    @Test
    void nullBecomesAFixedPlaceholder() {
        assertEquals("****", Logs.maskPhone(null));
    }

    @Test
    void numbersOfFourCharactersOrFewerAreFullyHidden() {
        assertEquals("****", Logs.maskPhone(""));
        assertEquals("****", Logs.maskPhone("12"));
        assertEquals("****", Logs.maskPhone("1234"));
    }

    @Test
    void fiveCharacterValueMasksOnlyTheFirstCharacter() {
        assertEquals("*2345", Logs.maskPhone("12345"));
    }
}
