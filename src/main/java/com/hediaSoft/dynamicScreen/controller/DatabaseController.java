package com.hediaSoft.dynamicScreen.controller;

import com.hediaSoft.dynamicScreen.dto.ConnectionRequest;
import com.hediaSoft.dynamicScreen.dto.ColumnMetadata;
import com.hediaSoft.dynamicScreen.service.DatabaseMetadataService;
import com.hediaSoft.dynamicScreen.service.DataService;
import com.hediaSoft.dynamicScreen.service.DynamicConnectionService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/db")
@RequiredArgsConstructor
public class DatabaseController {

    private final DynamicConnectionService connectionService;
    private final DatabaseMetadataService metadataService;
    private final DataService dataService;

    @PostMapping("/connect")
    public ResponseEntity<String> connect(@RequestBody ConnectionRequest connectionRequest, HttpSession session) {
        connectionService.connect(connectionRequest, session);
        return ResponseEntity.ok("Connection successful.");
    }

    @PostMapping("/disconnect")
    public ResponseEntity<String> disconnect(HttpSession session) {
        connectionService.disconnect(session);
        return ResponseEntity.ok("Disconnected successfully.");
    }

    @GetMapping("/tables")
    public ResponseEntity<List<String>> getTables(HttpSession session) throws SQLException {
        JdbcTemplate jdbcTemplate = connectionService.getJdbcTemplate(session);
        List<String> tables = metadataService.getTables(jdbcTemplate);
        return ResponseEntity.ok(tables);
    }

    @GetMapping("/tables/{tableName}/columns")
    public ResponseEntity<List<ColumnMetadata>> getColumns(
            @PathVariable String tableName,
            HttpSession session
    ) throws SQLException {
        JdbcTemplate jdbcTemplate = connectionService.getJdbcTemplate(session);
        List<ColumnMetadata> columns = metadataService.getColumns(jdbcTemplate, tableName);
        return ResponseEntity.ok(columns);
    }

    // --- Data Management Endpoints ---

    @GetMapping("/tables/{tableName}/data")
    public ResponseEntity<List<Map<String, Object>>> getData(
            @PathVariable String tableName,
            HttpSession session) {
        JdbcTemplate jdbcTemplate = connectionService.getJdbcTemplate(session);
        List<Map<String, Object>> data = dataService.getData(jdbcTemplate, tableName);
        return ResponseEntity.ok(data);
    }

    @PostMapping("/tables/{tableName}/data")
    public ResponseEntity<Integer> insertData(
            @PathVariable String tableName,
            @RequestBody Map<String, Object> data,
            HttpSession session) {
        JdbcTemplate jdbcTemplate = connectionService.getJdbcTemplate(session);
        int affectedRows = dataService.insertData(jdbcTemplate, tableName, data);
        return ResponseEntity.ok(affectedRows);
    }

    @PutMapping("/tables/{tableName}/data")
    public ResponseEntity<Integer> updateData(
            @PathVariable String tableName,
            @RequestParam String pkColumn,
            @RequestBody Map<String, Object> data,
            HttpSession session) {
        JdbcTemplate jdbcTemplate = connectionService.getJdbcTemplate(session);
        int affectedRows = dataService.updateData(jdbcTemplate, tableName, data, pkColumn);
        return ResponseEntity.ok(affectedRows);
    }

    @DeleteMapping("/tables/{tableName}/data")
    public ResponseEntity<Integer> deleteData(
            @PathVariable String tableName,
            @RequestBody Map<String, Object> pkData,
            HttpSession session) {
        JdbcTemplate jdbcTemplate = connectionService.getJdbcTemplate(session);
        int affectedRows = dataService.deleteData(jdbcTemplate, tableName, pkData);
        return ResponseEntity.ok(affectedRows);
    }
}
