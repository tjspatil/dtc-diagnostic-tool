package com.example.demo.model;

/**
 * Enumeration representing the different statuses of a Diagnostic Trouble Code
 */
public enum DTCStatus {
    ACTIVE("Active", "DTC is currently present and active"),
    INACTIVE("Inactive", "DTC was present but is no longer active"),
    PENDING("Pending", "DTC is not yet confirmed but detected"),
    CONFIRMED("Confirmed", "DTC has been confirmed after multiple detection cycles"),
    PERMANENT("Permanent", "DTC is stored permanently and requires service"),
    CLEARED("Cleared", "DTC has been manually cleared");

    private final String displayName;
    private final String description;

    DTCStatus(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Get DTCStatus from string value (case-insensitive)
     */
    public static DTCStatus fromString(String status) {
        if (status == null || status.trim().isEmpty()) {
            return INACTIVE;
        }
        
        for (DTCStatus dtcStatus : DTCStatus.values()) {
            if (dtcStatus.displayName.equalsIgnoreCase(status.trim()) || 
                dtcStatus.name().equalsIgnoreCase(status.trim())) {
                return dtcStatus;
            }
        }
        
        // Default fallback
        return INACTIVE;
    }

    @Override
    public String toString() {
        return displayName;
    }
}