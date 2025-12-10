package dao;

import model.Vehicle;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class VehiclesDao extends DataManager{

    public void insertVehicle(Vehicle vehicle){
        String sql = "INSERT INTO vehicles (VIN, `year`, make, model, vehicle_type, color, odometer, price) " +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        try(PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setString(1, vehicle.getVin());
            ps.setInt(2, vehicle.getYear());
            ps.setString(3, vehicle.getMake());
            ps.setString(4, vehicle.getModel());
            ps.setString(5, vehicle.getVehicleType());
            ps.setString(6, vehicle.getColor());
            ps.setInt(7, vehicle.getOdometer());
            ps.setDouble(8, vehicle.getPrice());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVehicle(String vin){
        String sql = "DELETE FROM vehicles WHERE VIN = ?";

        try(PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setString(1, vin);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Vehicle> getAllVehicles(){
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";

        try(PreparedStatement ps = getConnection().prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                String vin = rs.getString("VIN");
                int year = rs.getInt("year");
                String make = rs.getString("make");
                String model = rs.getString("model");
                String vehicleType = rs.getString("vehicle_type");
                String color = rs.getString("color");
                int odometer = rs.getInt("odometer");
                double price = rs.getDouble("price");
                vehicles.add(new Vehicle(vin, year, make, model, vehicleType, color, odometer, price));
            }
            return vehicles;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Vehicle> getVehiclesByPrice(double min, double max){
        List<Vehicle> filtered = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE price >= ? AND price <= ?";

        try(PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setDouble(1, min);
            ps.setDouble(2, max);

            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    String vin = rs.getString("VIN");
                    int year = rs.getInt("year");
                    String make = rs.getString("make");
                    String model = rs.getString("model");
                    String vehicleType = rs.getString("vehicle_type");
                    String color = rs.getString("color");
                    int odometer = rs.getInt("odometer");
                    double price = rs.getDouble("price");

                    filtered.add(new Vehicle(vin, year, make, model, vehicleType, color, odometer, price));
                }
                return filtered;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Vehicle> getVehiclesByMakeModel(String make, String model) {
        ArrayList<Vehicle> filtered = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE LOWER(make) = LOWER(?) OR LOWER(model) = LOWER(?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setString(1, make);
            ps.setString(2, model);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String vin = rs.getString("VIN");
                    int year = rs.getInt("year");
                    String vehicleMake = rs.getString("make");
                    String vehicleModel = rs.getString("model");
                    String vehicleType = rs.getString("vehicle_type");
                    String color = rs.getString("color");
                    int odometer = rs.getInt("odometer");
                    double price = rs.getDouble("price");

                    filtered.add(new Vehicle(vin, year, vehicleMake, vehicleModel, vehicleType, color, odometer, price));
                }
                return filtered;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Vehicle> getVehiclesByYear(int min, int max){
        List<Vehicle> filtered = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE `year` >= ? AND `year` <= ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setInt(1, min);
            ps.setInt(2, max);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String vin = rs.getString("VIN");
                    int year = rs.getInt("year");
                    String make = rs.getString("make");
                    String model = rs.getString("model");
                    String vehicleType = rs.getString("vehicle_type");
                    String color = rs.getString("color");
                    int odometer = rs.getInt("odometer");
                    double price = rs.getDouble("price");

                    filtered.add(new Vehicle(vin, year, make, model, vehicleType, color, odometer, price));
                }
                return filtered;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Vehicle> getVehiclesByColor(String color) {
        List<Vehicle> filtered = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE LOWER(color) = LOWER(?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setString(1, color);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String vin = rs.getString("VIN");
                    int year = rs.getInt("year");
                    String make = rs.getString("make");
                    String model = rs.getString("model");
                    String vehicleType = rs.getString("vehicle_type");
                    String vehicleColor = rs.getString("color");
                    int odometer = rs.getInt("odometer");
                    double price = rs.getDouble("price");

                    filtered.add(new Vehicle(vin, year, make, model, vehicleType, vehicleColor, odometer, price));
                }
                return filtered;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Vehicle> getVehiclesByMileage(int min, int max){
        List<Vehicle> filtered = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE odometer >= ? AND odometer <= ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setInt(1, min);
            ps.setInt(2, max);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String vin = rs.getString("VIN");
                    int year = rs.getInt("year");
                    String make = rs.getString("make");
                    String model = rs.getString("model");
                    String vehicleType = rs.getString("vehicle_type");
                    String color = rs.getString("color");
                    int odometer = rs.getInt("odometer");
                    double price = rs.getDouble("price");

                    filtered.add(new Vehicle(vin, year, make, model, vehicleType, color, odometer, price));
                }
                return filtered;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Vehicle> getVehiclesByType(String type){
        List<Vehicle> filtered = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE LOWER(vehicle_type) = LOWER(?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setString(1, type);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String vin = rs.getString("VIN");
                    int year = rs.getInt("year");
                    String make = rs.getString("make");
                    String model = rs.getString("model");
                    String vehicleType = rs.getString("vehicle_type");
                    String vehicleColor = rs.getString("color");
                    int odometer = rs.getInt("odometer");
                    double price = rs.getDouble("price");

                    filtered.add(new Vehicle(vin, year, make, model, vehicleType, vehicleColor, odometer, price));
                }
                return filtered;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Vehicle getVehicleByVin(String vin){
        String sql = "SELECT * FROM vehicles WHERE VIN = ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)){
            ps.setString(1, vin);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Vehicle(
                            rs.getString("VIN"),
                            rs.getInt("year"),
                            rs.getString("make"),
                            rs.getString("model"),
                            rs.getString("vehicle_type"),
                            rs.getString("color"),
                            rs.getInt("odometer"),
                            rs.getDouble("price")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
 