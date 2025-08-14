package com.hediaSoft.dynamicScreen.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DataService {

    /**
     * Fetches all data from a specific table.
     * Note: This is a non-paginated fetch and may be slow for very large tables.
     */
    public List<Map<String, Object>> getData(JdbcTemplate jdbcTemplate, String tableName) {
        // Basic protection against table name injection.
        // A robust solution would involve validating the table name against the list of known tables.
        if (!tableName.matches("[a-zA-Z0-9_]+")) {
            throw new IllegalArgumentException("Invalid table name format.");
        }
        String sql = "SELECT * FROM " + tableName;
        return jdbcTemplate.queryForList(sql);
    }

    public int insertData(JdbcTemplate jdbcTemplate, String tableName, Map<String, Object> data) {
        if (!tableName.matches("[a-zA-Z0-9_]+")) {
            throw new IllegalArgumentException("Invalid table name format.");
        }

        StringBuilder columns = new StringBuilder();
        StringBuilder placeholders = new StringBuilder();
        Object[] values = new Object[data.size()];
        int i = 0;
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            columns.append(entry.getKey()).append(",");
            placeholders.append("?,");
            values[i++] = entry.getValue();
        }
        columns.deleteCharAt(columns.length() - 1);
        placeholders.deleteCharAt(placeholders.length() - 1);

        String sql = String.format("INSERT INTO %s (%s) VALUES (%s)", tableName, columns.toString(), placeholders.toString());
        return jdbcTemplate.update(sql, values);
    }

    public int updateData(JdbcTemplate jdbcTemplate, String tableName, Map<String, Object> data, String pkColumn) {
        if (!tableName.matches("[a-zA-Z0-9_]+")) {
            throw new IllegalArgumentException("Invalid table name format.");
        }
        if (!pkColumn.matches("[a-zA-Z0-9_]+")) {
            throw new IllegalArgumentException("Invalid primary key column name format.");
        }

        StringBuilder setClause = new StringBuilder();
        Object[] values = new Object[data.size()];
        int i = 0;
        Object pkValue = null;

        for (Map.Entry<String, Object> entry : data.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(pkColumn)) {
                pkValue = entry.getValue();
            } else {
                setClause.append(entry.getKey()).append(" = ?,");
                values[i++] = entry.getValue();
            }
        }
        setClause.deleteCharAt(setClause.length() - 1);
        values[i] = pkValue;

        String sql = String.format("UPDATE %s SET %s WHERE %s = ?", tableName, setClause.toString(), pkColumn);
        return jdbcTemplate.update(sql, values);
    }

    public int deleteData(JdbcTemplate jdbcTemplate, String tableName, Map<String, Object> pkData) {
        if (!tableName.matches("[a-zA-Z0-9_]+")) {
            throw new IllegalArgumentException("Invalid table name format.");
        }

        StringBuilder whereClause = new StringBuilder();
        Object[] values = new Object[pkData.size()];
        int i = 0;
        for (Map.Entry<String, Object> entry : pkData.entrySet()) {
            whereClause.append(entry.getKey()).append(" = ? AND ");
            values[i++] = entry.getValue();
        }
        whereClause.setLength(whereClause.length() - 5); // Remove last " AND "

        String sql = String.format("DELETE FROM %s WHERE %s", tableName, whereClause.toString());
        return jdbcTemplate.update(sql, values);
    }
}
