package com.example.demo.service;

import com.example.demo.model.DTCCode;
import com.example.demo.model.DTCStatus;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.springframework.stereotype.Service;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class for managing Diagnostic Trouble Code operations
 */
@Service
public class DTCService {

    private List<DTCCode> dtcCodes = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Load DTC codes from a CSV file
     */
    public List<DTCCode> loadFromCSV(File file) throws IOException, CsvException {
        List<DTCCode> loadedCodes = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(new FileReader(file))) {
            List<String[]> records = reader.readAll();
            
            // Skip header row if present
            boolean hasHeader = records.size() > 0 && isHeaderRow(records.get(0));
            int startIndex = hasHeader ? 1 : 0;
            
            for (int i = startIndex; i < records.size(); i++) {
                String[] record = records.get(i);
                if (record.length >= 4) { // Minimum required fields
                    DTCCode dtc = parseCSVRecord(record);
                    if (dtc != null) {
                        loadedCodes.add(dtc);
                    }
                }
            }
        }
        
        this.dtcCodes = loadedCodes;
        return loadedCodes;
    }

    /**
     * Load DTC codes from a JSON file
     */
    public List<DTCCode> loadFromJSON(File file) throws IOException {
        List<DTCCode> loadedCodes = new ArrayList<>();
        
        JsonNode rootNode = objectMapper.readTree(file);
        
        // Handle both array format and object with array property
        JsonNode dtcArray = rootNode.isArray() ? rootNode : rootNode.get("dtcCodes");
        
        if (dtcArray != null && dtcArray.isArray()) {
            for (JsonNode dtcNode : dtcArray) {
                DTCCode dtc = parseJSONNode(dtcNode);
                if (dtc != null) {
                    loadedCodes.add(dtc);
                }
            }
        }
        
        this.dtcCodes = loadedCodes;
        return loadedCodes;
    }

    /**
     * Get all DTC codes
     */
    public List<DTCCode> getAllDTCs() {
        return new ArrayList<>(dtcCodes);
    }

    /**
     * Filter DTCs by status
     */
    public List<DTCCode> filterByStatus(DTCStatus status) {
        return dtcCodes.stream()
                .filter(dtc -> dtc.getStatus() == status)
                .collect(Collectors.toList());
    }

    /**
     * Filter DTCs by active/inactive
     */
    public List<DTCCode> filterByActive(boolean activeOnly) {
        return dtcCodes.stream()
                .filter(dtc -> !activeOnly || dtc.isActive())
                .collect(Collectors.toList());
    }

    /**
     * Search DTCs by text (code, description, or cause)
     */
    public List<DTCCode> search(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            return getAllDTCs();
        }
        
        String searchLower = searchText.toLowerCase().trim();
        return dtcCodes.stream()
                .filter(dtc -> 
                    (dtc.getCode() != null && dtc.getCode().toLowerCase().contains(searchLower)) ||
                    (dtc.getDescription() != null && dtc.getDescription().toLowerCase().contains(searchLower)) ||
                    (dtc.getPossibleCause() != null && dtc.getPossibleCause().toLowerCase().contains(searchLower)) ||
                    (dtc.getSystem() != null && dtc.getSystem().toLowerCase().contains(searchLower))
                )
                .collect(Collectors.toList());
    }

    /**
     * Get statistics about DTC codes
     */
    public Map<String, Integer> getStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        
        stats.put("Total", dtcCodes.size());
        stats.put("Active", (int) dtcCodes.stream().filter(DTCCode::isActive).count());
        stats.put("Inactive", (int) dtcCodes.stream().filter(dtc -> !dtc.isActive()).count());
        
        // Count by status
        for (DTCStatus status : DTCStatus.values()) {
            long count = dtcCodes.stream().filter(dtc -> dtc.getStatus() == status).count();
            stats.put(status.getDisplayName(), (int) count);
        }
        
        return stats;
    }

    /**
     * Export DTCs to CSV format
     */
    public String exportToCSV(List<DTCCode> dtcsToExport) {
        StringBuilder csv = new StringBuilder();
        
        // Header
        csv.append("Code,Description,Status,System,Severity,Possible Cause,Timestamp\n");
        
        // Data rows
        for (DTCCode dtc : dtcsToExport) {
            csv.append(escapeCSV(dtc.getCode())).append(",")
               .append(escapeCSV(dtc.getDescription())).append(",")
               .append(escapeCSV(dtc.getStatusText())).append(",")
               .append(escapeCSV(dtc.getSystem())).append(",")
               .append(escapeCSV(dtc.getSeverity())).append(",")
               .append(escapeCSV(dtc.getPossibleCause())).append(",")
               .append(dtc.getFormattedTimestamp()).append("\n");
        }
        
        return csv.toString();
    }

    // Helper methods

    private boolean isHeaderRow(String[] row) {
        return row.length > 0 && 
               (row[0].toLowerCase().contains("code") || 
                row[0].toLowerCase().contains("dtc"));
    }

    private DTCCode parseCSVRecord(String[] record) {
        try {
            DTCCode dtc = new DTCCode();
            
            // Required fields
            dtc.setCode(record[0].trim());
            dtc.setDescription(record[1].trim());
            dtc.setStatus(DTCStatus.fromString(record[2].trim()));
            dtc.setPossibleCause(record[3].trim());
            
            // Optional fields
            if (record.length > 4) dtc.setSystem(record[4].trim());
            if (record.length > 5) dtc.setSeverity(record[5].trim());
            if (record.length > 6) {
                try {
                    dtc.setTimestamp(LocalDateTime.parse(record[6].trim(), 
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                } catch (DateTimeParseException e) {
                    // Use current time if parsing fails
                    dtc.setTimestamp(LocalDateTime.now());
                }
            }
            
            return dtc;
        } catch (Exception e) {
            System.err.println("Error parsing CSV record: " + Arrays.toString(record) + " - " + e.getMessage());
            return null;
        }
    }

    private DTCCode parseJSONNode(JsonNode node) {
        try {
            DTCCode dtc = new DTCCode();
            
            dtc.setCode(getTextValue(node, "code"));
            dtc.setDescription(getTextValue(node, "description"));
            dtc.setStatus(DTCStatus.fromString(getTextValue(node, "status")));
            dtc.setPossibleCause(getTextValue(node, "possibleCause"));
            dtc.setSystem(getTextValue(node, "system"));
            dtc.setSeverity(getTextValue(node, "severity"));
            
            // Parse timestamp
            String timestampStr = getTextValue(node, "timestamp");
            if (timestampStr != null && !timestampStr.isEmpty()) {
                try {
                    dtc.setTimestamp(LocalDateTime.parse(timestampStr, 
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                } catch (DateTimeParseException e) {
                    dtc.setTimestamp(LocalDateTime.now());
                }
            }
            
            return dtc;
        } catch (Exception e) {
            System.err.println("Error parsing JSON node: " + node + " - " + e.getMessage());
            return null;
        }
    }

    private String getTextValue(JsonNode node, String fieldName) {
        JsonNode fieldNode = node.get(fieldName);
        return fieldNode != null ? fieldNode.asText() : "";
    }

    private String escapeCSV(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}