package dao;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public abstract class DataManager {
    protected BasicDataSource dataSource;

    public DataManager(){
        dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/car_dealership");
        dataSource.setUsername("user");
        dataSource.setPassword("pass");
    }

    protected Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
