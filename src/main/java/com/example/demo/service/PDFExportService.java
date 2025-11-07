package com.example.demo.service;

import com.example.demo.model.DTCCode;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * Service for generating PDF reports of DTC codes
 */
@Service
public class PDFExportService {

    private static final Font TITLE_FONT = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
    private static final Font HEADER_FONT = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
    private static final Font NORMAL_FONT = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);
    private static final Font SMALL_FONT = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL);

    /**
     * Export DTC codes to PDF report
     */
    public void exportToPDF(List<DTCCode> dtcCodes, Map<String, Integer> statistics, File outputFile) 
            throws DocumentException, IOException {
        
        Document document = new Document(PageSize.A4, 36, 36, 36, 36);
        PdfWriter.getInstance(document, new FileOutputStream(outputFile));
        
        document.open();
        
        // Add title
        addTitle(document);
        
        // Add summary statistics
        addStatistics(document, statistics);
        
        // Add DTC table
        addDTCTable(document, dtcCodes);
        
        // Add footer
        addFooter(document);
        
        document.close();
    }

    private void addTitle(Document document) throws DocumentException {
        Paragraph title = new Paragraph("Diagnostic Trouble Codes Report", TITLE_FONT);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20);
        document.add(title);
        
        Paragraph timestamp = new Paragraph(
            "Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), 
            NORMAL_FONT
        );
        timestamp.setAlignment(Element.ALIGN_CENTER);
        timestamp.setSpacingAfter(30);
        document.add(timestamp);
    }

    private void addStatistics(Document document, Map<String, Integer> statistics) throws DocumentException {
        Paragraph statsTitle = new Paragraph("Summary Statistics", HEADER_FONT);
        statsTitle.setSpacingAfter(10);
        document.add(statsTitle);
        
        PdfPTable statsTable = new PdfPTable(2);
        statsTable.setWidthPercentage(50);
        statsTable.setHorizontalAlignment(Element.ALIGN_LEFT);
        
        // Add statistics rows
        addStatRow(statsTable, "Total DTCs", statistics.getOrDefault("Total", 0).toString());
        addStatRow(statsTable, "Active DTCs", statistics.getOrDefault("Active", 0).toString());
        addStatRow(statsTable, "Inactive DTCs", statistics.getOrDefault("Inactive", 0).toString());
        
        document.add(statsTable);
        document.add(new Paragraph(" ", NORMAL_FONT)); // Spacer
    }

    private void addStatRow(PdfPTable table, String label, String value) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, NORMAL_FONT));
        labelCell.setBorder(Rectangle.NO_BORDER);
        labelCell.setPadding(5);
        
        PdfPCell valueCell = new PdfPCell(new Phrase(value, HEADER_FONT));
        valueCell.setBorder(Rectangle.NO_BORDER);
        valueCell.setPadding(5);
        valueCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        
        table.addCell(labelCell);
        table.addCell(valueCell);
    }

    private void addDTCTable(Document document, List<DTCCode> dtcCodes) throws DocumentException {
        Paragraph tableTitle = new Paragraph("Detailed DTC List", HEADER_FONT);
        tableTitle.setSpacingBefore(20);
        tableTitle.setSpacingAfter(10);
        document.add(tableTitle);
        
        // Create table with 6 columns
        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{15, 25, 12, 15, 10, 23}); // Column widths
        
        // Add headers
        addTableHeader(table, "Code");
        addTableHeader(table, "Description");
        addTableHeader(table, "Status");
        addTableHeader(table, "System");
        addTableHeader(table, "Severity");
        addTableHeader(table, "Possible Cause");
        
        // Add data rows
        for (DTCCode dtc : dtcCodes) {
            addTableCell(table, dtc.getCode());
            addTableCell(table, dtc.getDescription());
            addTableCell(table, dtc.getStatusText());
            addTableCell(table, dtc.getSystem() != null ? dtc.getSystem() : "-");
            addTableCell(table, dtc.getSeverity() != null ? dtc.getSeverity() : "-");
            addTableCell(table, dtc.getPossibleCause());
        }
        
        document.add(table);
    }

    private void addTableHeader(PdfPTable table, String headerText) {
        PdfPCell cell = new PdfPCell(new Phrase(headerText, HEADER_FONT));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setPadding(8);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }

    private void addTableCell(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text != null ? text : "", SMALL_FONT));
        cell.setPadding(5);
        cell.setVerticalAlignment(Element.ALIGN_TOP);
        table.addCell(cell);
    }

    private void addFooter(Document document) throws DocumentException {
        Paragraph footer = new Paragraph(
            "This report was generated by DTC Diagnostic Tool v1.0", 
            SMALL_FONT
        );
        footer.setAlignment(Element.ALIGN_CENTER);
        footer.setSpacingBefore(30);
        document.add(footer);
    }
}