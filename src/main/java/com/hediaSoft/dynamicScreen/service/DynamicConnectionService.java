package com.hediaSoft.dynamicScreen.service;

import com.hediaSoft.dynamicScreen.dto.ConnectionRequest;
import com.hediaSoft.dynamicScreen.exception.InvalidDatabaseConnectionException;
import jakarta.servlet.http.HttpSession;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.SQLException;

@Service
public class DynamicConnectionService {

    private static final String JDBC_TEMPLATE_SESSION_ATTRIBUTE = "dynamicJdbcTemplate";

    public void connect(ConnectionRequest connectionRequest, HttpSession session) {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl(connectionRequest.getUrl());
        dataSource.setUsername(connectionRequest.getUsername());
        dataSource.setPassword(connectionRequest.getPassword());

        try {
            // Test the connection
            dataSource.getConnection().close();
        } catch (SQLException e) {
            throw new InvalidDatabaseConnectionException("Could not establish connection to the database. Please check your credentials and URL.", e);
        }

        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        session.setAttribute(JDBC_TEMPLATE_SESSION_ATTRIBUTE, jdbcTemplate);
    }

    public JdbcTemplate getJdbcTemplate(HttpSession session) {
        JdbcTemplate jdbcTemplate = (JdbcTemplate) session.getAttribute(JDBC_TEMPLATE_SESSION_ATTRIBUTE);
        if (jdbcTemplate == null) {
            throw new IllegalStateException("No database connection found in the current session. Please connect first.");
        }
        return jdbcTemplate;
    }

    public void disconnect(HttpSession session) {
        session.removeAttribute(JDBC_TEMPLATE_SESSION_ATTRIBUTE);
    }
}
