package controller;

import entity.Flight;
import service.FlightService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class FlightController {
    FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    public List<Flight> getAllFlights() {
        return flightService.getFlights();
    }

    public Flight getFlight(int id) {
        return flightService.getFlight(id);
    }

    public boolean bookingSeats(Flight flightFromBooking, int countSeats) {
        return flightService.bookingSeats(flightFromBooking, countSeats);
    }

    public boolean cancelBookingSeats(Flight canceldFlight, int countSeats) {
        return flightService.cancelBookingSeats(canceldFlight, countSeats);
    }

    public List<Flight> findByDestination(String destination) {
        return flightService.findByDestination(destination);
    }

    public List<Flight> findByDestinationAndDateAndSizeFreeSeats(String destination, LocalDate departureDate, int sizeBooking) {
        return flightService.findByDestinationAndDateAndSizeFreeSeats(destination, departureDate, sizeBooking);
    }

    public Flight chooseFlightByNumber(String destination, LocalDate departureDate, int sizeBooking, int pozition) {
        return flightService.chooseFlightByNumber(destination, departureDate, sizeBooking, pozition);
    }

    public List<Flight> flightsForDay() {
        return flightService.flightsForDay();
    }
}
