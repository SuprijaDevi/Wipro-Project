package com.ticket;

public class MovieTicket {
    private int id;
    private String movieName;
    private String customerName;
    private int seats;
    private String status;

    public MovieTicket(String movieName, String customerName, int seats, String status) {
        this.movieName = movieName;
        this.customerName = customerName;
        this.seats = seats;
        this.status = status;
    }

    public MovieTicket() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
