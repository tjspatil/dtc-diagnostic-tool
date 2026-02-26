package com.example.demo.controller;

/**
 * JavaFX Controller for Automotive DTC Management Interface
 * 
 * Professional diagnostic trouble code management system designed for
 * automotive service centers, fleet management, and vehicle diagnostics.
 * 
 * Features:
 * - Asynchronous file loading (CSV/JSON) for ECU diagnostic data
 * - Real-time search and filtering for efficient DTC analysis
 * - Professional PDF report generation for service documentation
 * - Responsive UI optimized for automotive technician workflows
 * - Industry-standard DTC status lifecycle management
 * 
 * @author Tejas Patil - Vehicle Diagnostics Software Engineer
 * @version 1.0
 * @since 2025
 */

import com.example.demo.model.DTCCode;
import com.example.demo.model.DTCStatus;
import com.example.demo.service.DTCService;
import com.example.demo.service.PDFExportService;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

/**
 * JavaFX Controller for DTC Management
 */
@Component
public class DTCController implements Initializable {

    @Autowired
    private DTCService dtcService;

    @Autowired
    private PDFExportService pdfExportService;

    // FXML Controls
    @FXML private Button loadFileButton;
    @FXML private Button exportPdfButton;
    @FXML private TextField searchField;
    @FXML private ComboBox<String> statusFilter;
    @FXML private CheckBox activeOnlyFilter;
    
    @FXML private TableView<DTCCode> dtcTable;
    @FXML private TableColumn<DTCCode, String> codeColumn;
    @FXML private TableColumn<DTCCode, String> descriptionColumn;
    @FXML private TableColumn<DTCCode, String> statusColumn;
    @FXML private TableColumn<DTCCode, String> systemColumn;
    @FXML private TableColumn<DTCCode, String> severityColumn;
    @FXML private TableColumn<DTCCode, String> causesColumn;
    @FXML private TableColumn<DTCCode, String> timestampColumn;
    
    @FXML private Label totalLabel;
    @FXML private Label activeLabel;
    @FXML private Label inactiveLabel;
    @FXML private Label fileInfoLabel;
    @FXML private Label statusLabel;
    @FXML private Label selectedCountLabel;
    @FXML private VBox emptyStatePane;

    private ObservableList<DTCCode> allDTCs = FXCollections.observableArrayList();
    private ObservableList<DTCCode> filteredDTCs = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTable();
        setupFilters();
        setupEventHandlers();
        updateStatistics();
        updateEmptyState();
        setStatus("Ready - Load a CSV or JSON file to begin");
    }

    private void setupTable() {
        // Configure table columns
        codeColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("statusText"));
        systemColumn.setCellValueFactory(new PropertyValueFactory<>("system"));
        severityColumn.setCellValueFactory(new PropertyValueFactory<>("severity"));
        causesColumn.setCellValueFactory(new PropertyValueFactory<>("possibleCause"));
        timestampColumn.setCellValueFactory(new PropertyValueFactory<>("formattedTimestamp"));

        // Set table data
        dtcTable.setItems(filteredDTCs);

        // Configure row selection
        dtcTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        
        // Add row coloring based on status
        dtcTable.setRowFactory(tv -> {
            TableRow<DTCCode> row = new TableRow<>();
            row.itemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue == null) {
                    row.setStyle("");
                } else {
                    switch (newValue.getStatus()) {
                        case ACTIVE:
                        case CONFIRMED:
                            row.setStyle("-fx-background-color: #ffebee;"); // Light red
                            break;
                        case PENDING:
                            row.setStyle("-fx-background-color: #fff3e0;"); // Light orange  
                            break;
                        case PERMANENT:
                            row.setStyle("-fx-background-color: #fce4ec;"); // Light pink
                            break;
                        default:
                            row.setStyle("-fx-background-color: #f1f8e9;"); // Light green
                            break;
                    }
                }
            });
            return row;
        });
    }

    private void setupFilters() {
        // Setup status filter
        statusFilter.getItems().addAll("All", "Active", "Inactive");
        for (DTCStatus status : DTCStatus.values()) {
            statusFilter.getItems().add(status.getDisplayName());
        }
        statusFilter.setValue("All");
        
        // Initially disable export button
        exportPdfButton.setDisable(true);
    }

    private void setupEventHandlers() {
        // Update selection count when table selection changes
        dtcTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            int selected = dtcTable.getSelectionModel().getSelectedItems().size();
            selectedCountLabel.setText(selected + " selected");
        });
    }

    @FXML
    private void onLoadFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load DTC Data File");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("CSV Files", "*.csv"),
            new FileChooser.ExtensionFilter("JSON Files", "*.json"),
            new FileChooser.ExtensionFilter("All Files", "*.*")
        );

        Stage stage = (Stage) loadFileButton.getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            loadFileAsync(selectedFile);
        }
    }

    private void loadFileAsync(File file) {
        setStatus("Loading file: " + file.getName() + "...");
        loadFileButton.setDisable(true);

        Task<List<DTCCode>> loadTask = new Task<List<DTCCode>>() {
            @Override
            protected List<DTCCode> call() throws Exception {
                String fileName = file.getName().toLowerCase();
                if (fileName.endsWith(".csv")) {
                    return dtcService.loadFromCSV(file);
                } else if (fileName.endsWith(".json")) {
                    return dtcService.loadFromJSON(file);
                } else {
                    throw new IllegalArgumentException("Unsupported file format. Please use CSV or JSON files.");
                }
            }
        };

        loadTask.setOnSucceeded(e -> {
            List<DTCCode> loadedDTCs = loadTask.getValue();
            allDTCs.setAll(loadedDTCs);
            applyFilters();
            updateStatistics();
            updateEmptyState();
            fileInfoLabel.setText("Loaded: " + file.getName() + " (" + loadedDTCs.size() + " DTCs)");
            setStatus("Successfully loaded " + loadedDTCs.size() + " DTCs");
            exportPdfButton.setDisable(false);
            loadFileButton.setDisable(false);
        });

        loadTask.setOnFailed(e -> {
            Throwable exception = loadTask.getException();
            showError("Failed to load file", exception.getMessage());
            setStatus("Failed to load file: " + exception.getMessage());
            loadFileButton.setDisable(false);
        });

        Thread loadThread = new Thread(loadTask);
        loadThread.setDaemon(true);
        loadThread.start();
    }

    @FXML
    private void onSearch() {
        applyFilters();
    }

    @FXML
    private void onFilterChange() {
        applyFilters();
    }

    private void applyFilters() {
        List<DTCCode> filtered = allDTCs;

        // Apply search filter
        String searchText = searchField.getText();
        if (searchText != null && !searchText.trim().isEmpty()) {
            filtered = dtcService.search(searchText);
        }

        // Apply status filter
        String statusFilterValue = statusFilter.getValue();
        if (statusFilterValue != null && !statusFilterValue.equals("All")) {
            if (statusFilterValue.equals("Active")) {
                filtered = filtered.stream()
                    .filter(DTCCode::isActive)
                    .toList();
            } else if (statusFilterValue.equals("Inactive")) {
                filtered = filtered.stream()
                    .filter(dtc -> !dtc.isActive())
                    .toList();
            } else {
                // Filter by specific status
                DTCStatus status = DTCStatus.fromString(statusFilterValue);
                filtered = filtered.stream()
                    .filter(dtc -> dtc.getStatus() == status)
                    .toList();
            }
        }

        // Apply active only filter
        if (activeOnlyFilter.isSelected()) {
            filtered = filtered.stream()
                .filter(DTCCode::isActive)
                .toList();
        }

        filteredDTCs.setAll(filtered);
        selectedCountLabel.setText("0 selected");
        updateEmptyState();
    }

    @FXML
    private void onExportPDF() {
        if (filteredDTCs.isEmpty()) {
            showWarning("No Data", "No DTCs to export. Please load a file first.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Export DTC Report");
        fileChooser.setInitialFileName("DTC_Report.pdf");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("PDF Files", "*.pdf")
        );

        Stage stage = (Stage) exportPdfButton.getScene().getWindow();
        File selectedFile = fileChooser.showSaveDialog(stage);

        if (selectedFile != null) {
            exportPDFAsync(selectedFile);
        }
    }

    private void exportPDFAsync(File file) {
        setStatus("Exporting PDF report...");
        exportPdfButton.setDisable(true);

        Task<Void> exportTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                Map<String, Integer> statistics = dtcService.getStatistics();
                pdfExportService.exportToPDF(filteredDTCs, statistics, file);
                return null;
            }
        };

        exportTask.setOnSucceeded(e -> {
            setStatus("PDF report exported successfully: " + file.getName());
            exportPdfButton.setDisable(false);
            showInfo("Export Complete", "PDF report has been saved to:\n" + file.getAbsolutePath());
        });

        exportTask.setOnFailed(e -> {
            Throwable exception = exportTask.getException();
            showError("Export Failed", "Failed to export PDF: " + exception.getMessage());
            setStatus("PDF export failed: " + exception.getMessage());
            exportPdfButton.setDisable(false);
        });

        Thread exportThread = new Thread(exportTask);
        exportThread.setDaemon(true);
        exportThread.start();
    }

    private void updateStatistics() {
        if (dtcService != null) {
            Map<String, Integer> stats = dtcService.getStatistics();
            totalLabel.setText("Total: " + stats.getOrDefault("Total", 0));
            activeLabel.setText("Active: " + stats.getOrDefault("Active", 0));
            inactiveLabel.setText("Inactive: " + stats.getOrDefault("Inactive", 0));
        }
    }

    private void updateEmptyState() {
        if (emptyStatePane != null) {
            boolean empty = filteredDTCs.isEmpty();
            emptyStatePane.setVisible(empty);
            emptyStatePane.setManaged(empty);
        }
    }

    private void setStatus(String message) {
        Platform.runLater(() -> statusLabel.setText(message));
    }

    private void showError(String title, String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }

    private void showWarning(String title, String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }

    private void showInfo(String title, String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
}