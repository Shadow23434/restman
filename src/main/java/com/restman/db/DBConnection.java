package com.restman.db;

import com.zaxxer.hikari.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class DBConnection {
    private static final HikariDataSource ds;
    static {
        Properties props = new Properties();
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) throw new RuntimeException("Cannot find db.properties");
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load db.properties", e);
        }
        HikariConfig cfg = new HikariConfig();
        String driverClass = props.getProperty("driverClass");
        if (driverClass != null && !driverClass.isBlank()) {
            try {
                Class.forName(driverClass);
                cfg.setDriverClassName(driverClass);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("Driver class not found: " + driverClass, e);
            }
        }
        cfg.setJdbcUrl(props.getProperty("jdbcUrl"));
        cfg.setUsername(props.getProperty("username"));
        cfg.setPassword(props.getProperty("password"));
        String maxPool = props.getProperty("maximumPoolSize");
        if (maxPool != null) cfg.setMaximumPoolSize(Integer.parseInt(maxPool));

        cfg.setConnectionTimeout(15000);
        cfg.setValidationTimeout(5000);
        cfg.setIdleTimeout(600000); // 10 min
        cfg.setMaxLifetime(1800000); // 30 min
        ds = new HikariDataSource(cfg);
    }
    public static Connection getConnection() throws SQLException { return ds.getConnection(); }
}
