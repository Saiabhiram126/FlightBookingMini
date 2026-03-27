package com.example.flightbooking.util;

import lombok.experimental.UtilityClass;
import java.util.UUID;

@UtilityClass
public class BookingReferenceGenerator {

    private static final String PREFIX = "BK";
    private static final int REFERENCE_LENGTH = 10;

    public String generateBookingReference() {
        String uuid = UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
        String reference = uuid.substring(0, REFERENCE_LENGTH - PREFIX.length());
        return PREFIX + reference;
    }

    public boolean isValidBookingReference(String reference) {
        return reference != null && 
               reference.startsWith(PREFIX) && 
               reference.length() == REFERENCE_LENGTH;
    }
}
