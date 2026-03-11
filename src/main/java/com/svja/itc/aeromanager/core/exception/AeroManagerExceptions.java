package com.svja.itc.aeromanager.core.exception;

public final class AeroManagerExceptions {

    private AeroManagerExceptions() {}

    public static class EntityNotFoundException extends RuntimeException {
        public EntityNotFoundException(String entityName, Long id) {
            super(String.format("%s with id %d was not found", entityName, id));
        }
    }

    public static class DuplicateEntityException extends RuntimeException {
        public DuplicateEntityException(String entityName, String field, String value) {
            super(String.format("%s with %s '%s' already exists", entityName, field, value));
        }
    }

    public static class InvalidOperationException extends RuntimeException {
        public InvalidOperationException(String message) {
            super(message);
        }
    }

    public static class InvalidFlightTimeException extends RuntimeException {
        public InvalidFlightTimeException(String flightNumber) {
            super(String.format("Departure time must be before arrival time for flight: %s", flightNumber));
        }
    }

    public static class AircraftNotAvailableException extends RuntimeException {
        public AircraftNotAvailableException(Long aircraftId) {
            super(String.format("Aircraft with id %d is not ACTIVE and cannot be assigned to a flight", aircraftId));
        }
    }

    public static class SameAirportException extends RuntimeException {
        public SameAirportException() {
            super("Origin and destination airports must be different");
        }
    }
}
