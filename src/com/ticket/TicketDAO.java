package com.ticket;

import java.sql.*;
import java.util.ArrayList;

public class TicketDAO {

    private Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ticketdb",
                "root",
                "101719"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    // Add Ticket
    public void bookTicket(MovieTicket t) {
        try {
            Connection con = getConnection();
            String query = "INSERT INTO tickets (movie_name, customer_name, seats, status) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, t.getMovieName());
            ps.setString(2, t.getCustomerName());
            ps.setInt(3, t.getSeats());
            ps.setString(4, t.getStatus());
            ps.executeUpdate();
            System.out.println("🎉 Ticket Booked Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Tickets
    public ArrayList<MovieTicket> getAllTickets() {
        ArrayList<MovieTicket> list = new ArrayList<>();
        try {
            Connection con = getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM tickets");

            while (rs.next()) {
                MovieTicket t = new MovieTicket();
                t.setId(rs.getInt("id"));
                t.setMovieName(rs.getString("movie_name"));
                t.setCustomerName(rs.getString("customer_name"));
                t.setSeats(rs.getInt("seats"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Cancel Ticket
    public void cancelTicket(int id) {
        try {
            Connection con = getConnection();
            String query = "DELETE FROM tickets WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("❌ Ticket Cancelled!");
            else
                System.out.println("Ticket ID not found.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
