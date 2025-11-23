package service;

import dao.CollectionFlightDao;
import dao.FlightDao;
import entity.Flight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FlightService {
    private FlightDao flightDao;

    public FlightService(FlightDao flightDao) {
        this.flightDao = flightDao;
    }

    public List<Flight> getFlights() {
        return flightDao.getFlights();
    }

    public Flight getFlight(int id) {
        return flightDao.getFlight(id);
    }

    public boolean bookingSeats(Flight flightFromBooking, int countSeats) {
        Flight flight = flightDao.getFlight(flightFromBooking.getId());
        if (flight == null) {
            return false;
        }
        flight.bookingSeats(countSeats);
        flightDao.updateFlight(flight);
        return true;
    }

    public boolean cancelBookingSeats(Flight canceldFlight, int countSeats) {
        if (flightDao.getFlight(canceldFlight.getId()) == null) {
            return false;
        }
        Flight flightFromDao = flightDao.getFlight(canceldFlight.getId());
        flightFromDao.cancelBookingSeats(countSeats);
        flightDao.updateFlight(flightFromDao);
        return true;
    }

    public List<Flight> findByDestination(String destination) {
        List<Flight> flights = flightDao.getFlights();
        List<Flight> flightsByDestination = flights.stream()
                .filter(f -> f.getDestination().equals(destination))
                .collect(Collectors.toList());
        return flightsByDestination;
    }

    public List<Flight> findByDestinationAndDateAndSizeFreeSeats(String destination, LocalDate departureDate, int sizeBooking) {
        List<Flight> flights = flightDao.getFlights();
        List<Flight> flightsByDestinationAndDataAndSizeFreeSeats = flights.stream()
                .filter(flight -> flight.getDestination().equals(destination))
                .filter(flight -> flight.getDepartureDate().isEqual(departureDate))
                .filter(flight -> flight.getFreeSeat() >= sizeBooking)
                .collect(Collectors.toList());
        return flightsByDestinationAndDataAndSizeFreeSeats;
    }

    public List<Flight> flightsForDay() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nowPlusDay = now.plusDays(1);
        List<Flight> flights = flightDao.getFlights();
        List<Flight> flightsForDay = flights.stream()
                .filter(flight -> {
                    LocalDateTime departure = LocalDateTime.of(
                            flight.departureDate,
                            flight.depatureTime
                    );
                    return departure.isAfter(now) && departure.isBefore(nowPlusDay);
                })
                .toList();

        return flightsForDay;
    }

    public static void main(String[] args) {
        FlightService flightService = new FlightService(new CollectionFlightDao());
        System.out.println(flightService.getFlights());
        System.out.println("-------------");
        //LocalDate localDate=LocalDate.of(2025,11,24);
        //System.out.println(flightService.findByDestinationAndDateAndSizeFreeSeats("Lviv", localDate, 5));
        //System.out.println(flightService.getFlight(99));
    }
}

