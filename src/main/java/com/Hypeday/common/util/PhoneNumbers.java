package com.Hypeday.common.util;


import com.Hypeday.common.ApiException;
import org.springframework.http.HttpStatus;

/** "9876543210", "+91 98765 43210", "09876543210" → "+919876543210" */
public final class PhoneNumbers {

    private PhoneNumbers() {}   // utility class, no objects

    public static String normalizeIndian(String raw) {
        if (raw == null) throw new ApiException(HttpStatus.BAD_REQUEST, "Phone is required");
        String digits = raw.replaceAll("[^0-9]", "");          // keep only digits
        if (digits.length() == 12 && digits.startsWith("91")) {
            digits = digits.substring(2);                        // remove 91
        } else if (digits.length() == 11 && digits.startsWith("0")) {
            digits = digits.substring(1);                        // remove leading 0
        }
        if (!digits.matches("[6-9]\\d{9}")) {                    // Indian mobiles start 6-9
            throw new ApiException(HttpStatus.BAD_REQUEST, "Enter a valid 10-digit Indian mobile number");
        }
        return "+91" + digits;
    }
}
