package com.example.flightbooking.constant;

public class ApiConstants {

    // API Versions
    public static final String API_V1 = "/api/v1";

    // Endpoints
    public static final String FLIGHTS_ENDPOINT = API_V1 + "/flights";
    public static final String BOOKINGS_ENDPOINT = API_V1 + "/bookings";
    public static final String PASSENGERS_ENDPOINT = API_V1 + "/passengers";

    // Pagination
    public static final int DEFAULT_PAGE = 0;
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;

    // Messages
    public static final String SUCCESS = "Operation completed successfully";
    public static final String CREATED = "Resource created successfully";
    public static final String UPDATED = "Resource updated successfully";
    public static final String DELETED = "Resource deleted successfully";

    // Error Messages
    public static final String NOT_FOUND = "Requested resource not found";
    public static final String BAD_REQUEST = "Invalid request parameters";
    public static final String INTERNAL_ERROR = "An unexpected error occurred";
    public static final String UNAUTHORIZED = "Unauthorized access";

    // Booking Status
    public static final String BOOKING_PENDING = "PENDING";
    public static final String BOOKING_CONFIRMED = "CONFIRMED";
    public static final String BOOKING_CANCELLED = "CANCELLED";
    public static final String BOOKING_COMPLETED = "COMPLETED";

    // Flight Status
    public static final String FLIGHT_SCHEDULED = "SCHEDULED";
    public static final String FLIGHT_IN_FLIGHT = "IN_FLIGHT";
    public static final String FLIGHT_COMPLETED = "COMPLETED";
    public static final String FLIGHT_CANCELLED = "CANCELLED";

    private ApiConstants() {
        throw new AssertionError("Cannot instantiate constants class");
    }
}
