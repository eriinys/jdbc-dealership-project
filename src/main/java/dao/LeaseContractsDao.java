package dao;

import model.LeaseContract;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class LeaseContractsDao extends DataManager{


    public void addLeaseContract(LeaseContract lease){
        String sql = "INSERT INTO lease_contract (VIN, sales_date)" +
                "VALUE(?, ?)";

        try(PreparedStatement ps = getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)){
            ps.setString(1, lease.getVehicle().getVin());
            ps.setDate(2, Date.valueOf(lease.getDate()));
            ps.executeUpdate();

            try(ResultSet keys = ps.getGeneratedKeys()){
                if(keys.next()){
                    int salesId = keys.getInt(1);
                    System.out.printf("Contract successfully added. New lease contract ID is: %d", salesId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
