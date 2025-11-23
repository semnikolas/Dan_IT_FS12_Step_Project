package dao;

import entity.Flight;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CollectionFlightDao implements FlightDao {
    private String filePath = "src/main/java/dao/";
    private String fileName = "flight.dat";
    private List<Flight> flights;

    public CollectionFlightDao() {
        generateFlight();
    }

    private void generateFlight() {
        Random random = new Random();
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        List<String> destination = List.of("Poltava", "Kharkiv", "Odesa", "Lviv", "Cherkasy", "Uzhhorod", "Ivano-Frankivsk");
        this.flights = new ArrayList<>();
        int id = 1;
        for (int i = 0; i < 100; i++) {
            if (i == 40) {
                date = date.plusDays(1);
            }
            if (i == 60) {
                date = date.plusDays(1);
            }
            time = time.plusHours(1);
            int freeSeats = random.nextInt(30);
            int pozitionDestination = random.nextInt(destination.size());
            Flight flight = new Flight(id, "Kyiv", destination.get(pozitionDestination), date, time, freeSeats);
            id++;
            flights.add(flight);
        }
        System.out.println(flights);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(flights);
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    @Override
    public void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            flights = (List<Flight>) ois.readObject();
        } catch (Exception e) {
            throw new RuntimeException("Error loading file", e);
        }
    }

    @Override
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(flights);
        } catch (Exception e) {
            throw new RuntimeException("Error seve file", e);
        }
    }

    @Override
    public boolean addFlight(Flight flight) {
        if (!flights.contains(flight)) {
            flights.add(flight);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateFlight(Flight flight) {
        if (flights.contains(flight)) {
            flights.set(flights.indexOf(flight), flight);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteFlight(Flight flight) {
        if (flights.contains(flight)) {
            flights.remove(flight);
        }
        return false;
    }

    @Override
    public Flight getFlight(int id) {
        Flight flight = new Flight(id);
        if (flights.contains(flight)) {
            return flights.get(flights.indexOf(flight));
        }
        return null;
    }

    @Override
    public List<Flight> getFlights() {
        loadFromFile();
        return flights;
    }
}

