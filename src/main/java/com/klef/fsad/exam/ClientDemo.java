package com.klef.fsad.exam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Scanner;

public class ClientDemo {

    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/fsadendexam";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            initializeDatabase();

            while (true) {
                System.out.println("\nHospital Management");
                System.out.println("1. Insert Hospital Record");
                System.out.println("2. View Hospital Record By ID");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        insertHospital(scanner);
                        break;
                    case 2:
                        viewHospitalById(scanner);
                        break;
                    case 3:
                        System.out.println("Exiting application.");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void initializeDatabase() throws SQLException {
        try (Connection connection = DriverManager.getConnection(MYSQL_URL, DB_USER, DB_PASSWORD);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS fsadendexam");
        }

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS hospital (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "name VARCHAR(100) NOT NULL, " +
                            "description VARCHAR(500), " +
                            "hospital_date DATE, " +
                            "status VARCHAR(30), " +
                            "location VARCHAR(100), " +
                            "contact_number VARCHAR(20), " +
                            "total_beds INT" +
                            ")"
            );
        }
    }

    private static void insertHospital(Scanner scanner) throws SQLException {
        System.out.print("Enter hospital name: ");
        String name = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter status: ");
        String status = scanner.nextLine();

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        System.out.print("Enter contact number: ");
        String contactNumber = scanner.nextLine();

        System.out.print("Enter total beds: ");
        int totalBeds = Integer.parseInt(scanner.nextLine());

        Hospital hospital = new Hospital(name, description, date, status, location, contactNumber, totalBeds);

        String sql = "INSERT INTO hospital " +
                "(name, description, hospital_date, status, location, contact_number, total_beds) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, hospital.getName());
            statement.setString(2, hospital.getDescription());
            statement.setDate(3, java.sql.Date.valueOf(hospital.getDate()));
            statement.setString(4, hospital.getStatus());
            statement.setString(5, hospital.getLocation());
            statement.setString(6, hospital.getContactNumber());
            statement.setInt(7, hospital.getTotalBeds());
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    hospital.setId(keys.getInt(1));
                }
            }
        }

        System.out.println("Hospital record inserted successfully with ID: " + hospital.getId());
    }

    private static void viewHospitalById(Scanner scanner) throws SQLException {
        System.out.print("Enter hospital ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        String sql = "SELECT * FROM hospital WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    System.out.println("No hospital record found for ID: " + id);
                    return;
                }

                Hospital hospital = new Hospital();
                hospital.setId(resultSet.getInt("id"));
                hospital.setName(resultSet.getString("name"));
                hospital.setDescription(resultSet.getString("description"));
                hospital.setDate(resultSet.getDate("hospital_date").toLocalDate());
                hospital.setStatus(resultSet.getString("status"));
                hospital.setLocation(resultSet.getString("location"));
                hospital.setContactNumber(resultSet.getString("contact_number"));
                hospital.setTotalBeds(resultSet.getInt("total_beds"));

                printHospital(hospital);
            }
        }
    }

    private static void printHospital(Hospital hospital) {
        System.out.println("\nHospital Details");
        System.out.println("ID: " + hospital.getId());
        System.out.println("Name: " + hospital.getName());
        System.out.println("Description: " + hospital.getDescription());
        System.out.println("Date: " + hospital.getDate());
        System.out.println("Status: " + hospital.getStatus());
        System.out.println("Location: " + hospital.getLocation());
        System.out.println("Contact Number: " + hospital.getContactNumber());
        System.out.println("Total Beds: " + hospital.getTotalBeds());
    }
}
