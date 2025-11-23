package entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Flight implements Serializable {
    private int id;
    public String departure;
    public String destination;
    public LocalDate departureDate;
    public LocalTime depatureTime;
    private int freeSeat;

    public Flight(int id, String departure, String destination, LocalDate departureDate, LocalTime depatureTime, int freeSeat) {
        this.id = id;
        this.departure = departure;
        this.destination = destination;
        this.departureDate = departureDate;
        this.depatureTime = depatureTime;
        this.freeSeat = freeSeat;
    }

    public Flight(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public LocalTime getDepatureTime() {
        return depatureTime;
    }

    public void setDepatureTime(LocalTime depatureTime) {
        this.depatureTime = depatureTime;
    }

    public int getFreeSeat() {
        return freeSeat;
    }

    public void setFreeSeat(int freeSeat) {
        this.freeSeat = freeSeat;
    }

    public void bookingSeats(int countSeats) {
        if (countSeats > freeSeat) {
            throw new RuntimeException("you cant booking  seats more than " + freeSeat);
        } else freeSeat -= countSeats;
    }

    public void cancelBookingSeats(int countSeats) {
        freeSeat += countSeats;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Flight flight = (Flight) o;
        return id == flight.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public String fligthInfo() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
        return
                "Flight{" +
                        "id=" + id +
                        ", departure='" + departure + '\'' +
                        ", destination='" + destination + '\'' +
                        ", departureDate=" + departureDate +
                        ", depatureTime=" + fmt.format(depatureTime) +
                        ", freeSeat=" + freeSeat +
                        '}' + "\n";
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
        return "Flight id=" + id +
                ", departure='" + departure +
                ", destination='" + destination +
                ", departureDate=" + departureDate +
                ", depatureTime=" + fmt.format(depatureTime) + "\n";
    }
}
