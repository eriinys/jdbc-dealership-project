package dao;

import model.SalesContract;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class SalesContractsDao extends DataManager{

    public void addSalesContract(SalesContract sales){
        String sql = "INSERT INTO sales_contract (VIN, sales_date)" +
                "VALUE(?, ?)";

        try(PreparedStatement ps = getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)){
            ps.setString(1, sales.getVehicle().getVin());
            ps.setDate(2, Date.valueOf(sales.getDate()));
            ps.executeUpdate();

            try(ResultSet keys = ps.getGeneratedKeys()){
                if(keys.next()){
                    int salesId = keys.getInt(1);
                    System.out.printf("Contract successfully added. New sales contract ID is: %d", salesId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
