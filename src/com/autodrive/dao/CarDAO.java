package com.autodrive.dao;

import com.autodrive.models.Car;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CarDAO {

      // Method to add a new car to the fleet
      public boolean addCar(Car car) {

            String sql = "INSERT INTO CARS (Plate_Number, Brand_Model, Daily_Rate, Current_Mileage, Status) VALUES (?, ?, ?, ?, ?)";

            try (Connection conn = DatabaseConnection.getConnection()) {

                  // Your defensive check
                  if (conn == null) {
                        System.out.println("Error: no database connection.");
                        return false;
                  }

                  try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                        stmt.setString(1, car.getPlateNumber());
                        stmt.setString(2, car.getBrandModel());
                        stmt.setBigDecimal(3, car.getDailyRate());
                        stmt.setInt(4, car.getCurrentMileage());

                        // Converting Enum to String for MySQL compatibility
                        stmt.setString(5, toDatabaseStatus(car.getStatus()));
                        return stmt.executeUpdate() > 0;
                  }

            } catch (SQLException e) {
                  System.out.println("Error saving car: " + e.getMessage());
                  return false;
            }
      }

      public boolean updateCarStatus(int carId, Car.CarStatus newStatus) {
            String sql = "UPDATE cars SET Status = ? WHERE Car_ID = ?";

            try (Connection conn = DatabaseConnection.getConnection()) {
                  if (conn == null) {
                        System.out.println("Error: no database connection.");
                        return false;
                  }

                  try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                        stmt.setString(1, toDatabaseStatus(newStatus));
                        stmt.setInt(2, carId);
                        return stmt.executeUpdate() > 0;
                  }
            } catch (SQLException e) {
                  System.out.println("Error updating car status: " + e.getMessage());
                  return false;
            }
      }

      private String toDatabaseStatus(Car.CarStatus status) {
            switch (status) {
                  case AVAILABLE:
                        return "Available";
                  case RENTED:
                        return "Rented";
                  case MAINTENANCE:
                        return "Maintenance";
                  case RETIRED:
                        return "Retired";
                  default:
                        throw new IllegalArgumentException("Unknown car status.");
            }
      }
}