package com.restman.dao;

import com.restman.db.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public abstract class DAO {
    protected Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }
}

