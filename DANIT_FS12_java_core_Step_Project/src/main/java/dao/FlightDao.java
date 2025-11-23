package dao;

import entity.Flight;

import java.util.List;

public interface FlightDao {
    boolean addFlight(Flight flight);

    boolean updateFlight(Flight flight);

    boolean deleteFlight(Flight flight);

    Flight getFlight(int id);

    List<Flight> getFlights();

    void loadFromFile();
    void saveToFile();
}
