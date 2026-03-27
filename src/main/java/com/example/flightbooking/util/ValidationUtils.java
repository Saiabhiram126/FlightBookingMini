package com.example.flightbooking.util;

import lombok.experimental.UtilityClass;
import java.math.BigDecimal;

@UtilityClass
public class ValidationUtils {

    public boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.isBlank()) {
            return false;
        }
        return phone.matches("^[0-9]{10}$");
    }

    public boolean isValidPassportNumber(String passport) {
        if (passport == null || passport.isBlank()) {
            return false;
        }
        return passport.length() >= 5 && passport.length() <= 15;
    }

    public boolean isPositiveAmount(BigDecimal amount) {
        if (amount == null) {
            return false;
        }
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    public boolean isValidNumberOfSeats(Integer seats) {
        return seats != null && seats > 0 && seats <= 500;
    }
}
