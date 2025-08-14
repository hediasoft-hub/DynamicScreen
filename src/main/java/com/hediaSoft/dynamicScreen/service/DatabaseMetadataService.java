package com.hediaSoft.dynamicScreen.service;

import com.hediaSoft.dynamicScreen.dto.ColumnMetadata;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class DatabaseMetadataService {

    public List<String> getTables(JdbcTemplate jdbcTemplate) throws SQLException {
        return jdbcTemplate.execute((Connection con) -> {
            List<String> tables = new ArrayList<>();
            DatabaseMetaData metaData = con.getMetaData();
            ResultSet rs = metaData.getTables(con.getCatalog(), null, "%", new String[]{"TABLE"});
            while (rs.next()) {
                tables.add(rs.getString("TABLE_NAME"));
            }
            return tables;
        });
    }

    public List<ColumnMetadata> getColumns(JdbcTemplate jdbcTemplate, String tableName) throws SQLException {
        return jdbcTemplate.execute((Connection con) -> {
            List<ColumnMetadata> columns = new ArrayList<>();
            DatabaseMetaData metaData = con.getMetaData();
            ResultSet rs = metaData.getColumns(con.getCatalog(), null, tableName, null);
            while (rs.next()) {
                columns.add(new ColumnMetadata(
                        rs.getString("COLUMN_NAME"),
                        rs.getString("TYPE_NAME"),
                        rs.getInt("COLUMN_SIZE")
                ));
            }
            return columns;
        });
    }
}
