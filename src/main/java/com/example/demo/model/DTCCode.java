package com.example.demo.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * DTC (Diagnostic Trouble Code) Data Model
 * 
 * Represents automotive diagnostic trouble codes with comprehensive
 * information including status, severity, and system classification.
 * 
 * @author Tejas Patil
 * @version 1.0
 * @since 2025
 */
public class DTCCode {
    private String code;
    private String description;
    private DTCStatus status;
    private String possibleCause;
    private LocalDateTime timestamp;
    private String system;
    private String severity;

    // Default constructor
    public DTCCode() {
        this.timestamp = LocalDateTime.now();
    }

    // Full constructor
    public DTCCode(String code, String description, DTCStatus status, String possibleCause, String system, String severity) {
        this.code = code;
        this.description = description;
        this.status = status;
        this.possibleCause = possibleCause;
        this.system = system;
        this.severity = severity;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DTCStatus getStatus() {
        return status;
    }

    public void setStatus(DTCStatus status) {
        this.status = status;
    }

    public String getPossibleCause() {
        return possibleCause;
    }

    public void setPossibleCause(String possibleCause) {
        this.possibleCause = possibleCause;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getSystem() {
        return system;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    // Utility methods for JavaFX TableView
    public String getStatusText() {
        return status != null ? status.getDisplayName() : "Unknown";
    }

    public String getFormattedTimestamp() {
        return timestamp != null ? timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) : "";
    }

    // Check if DTC is active
    public boolean isActive() {
        return status == DTCStatus.ACTIVE || status == DTCStatus.CONFIRMED;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s)", code, description, getStatusText());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DTCCode dtcCode = (DTCCode) obj;
        return code != null ? code.equals(dtcCode.code) : dtcCode.code == null;
    }

    @Override
    public int hashCode() {
        return code != null ? code.hashCode() : 0;
    }
}