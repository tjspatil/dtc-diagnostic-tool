# DTC Diagnostic Tool

**Developed by Tejas Patil**

A powerful JavaFX application for managing and analyzing Diagnostic Trouble Codes (DTCs) from automotive ECUs, built with Spring Framework and Maven. This project demonstrates enterprise-level software architecture, modern UI development, and professional development practices.

![DTC Application](https://img.shields.io/badge/JavaFX-21.0.1-blue) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green) ![Maven](https://img.shields.io/badge/Maven-3.9.11-orange) ![Java](https://img.shields.io/badge/Java-17+-red) ![License](https://img.shields.io/badge/License-MIT-yellow)

## 🚗 Overview

This application provides a comprehensive solution for **Vehicle Diagnostics Software Engineers**, automotive technicians, and service professionals to load, analyze, and manage Diagnostic Trouble Codes (DTCs). It supports both CSV and JSON file formats and offers advanced filtering, searching, and reporting capabilities.

**Perfect for automotive professionals working with:**
- 🔧 ECU diagnostic data analysis
- 📊 Fleet management DTC reporting  
- 🚗 Vehicle service center operations
- 📈 Diagnostic trend analysis and documentation

## ✨ Key Features

### 📊 **Data Management**
- **Load DTC Data**: Import from CSV or JSON files
- **Multiple File Formats**: Support for both CSV and JSON data sources
- **Real-time Statistics**: View total, active, and inactive DTC counts
- **Smart Filtering**: Filter by status (Active, Inactive, Pending, Confirmed, etc.)
- **Advanced Search**: Search across codes, descriptions, and possible causes

### 🔍 **Analysis & Visualization**
- **TableView Display**: Comprehensive table with sortable columns
- **Color-coded Rows**: Visual status indication (Active=Red, Pending=Orange, etc.)
- **Status Tracking**: Track DTC lifecycle from pending to confirmed
- **System Classification**: Organize by automotive system (Engine, Transmission, etc.)
- **Severity Levels**: Categorize by severity (High, Medium, Low)

### 📤 **Export & Reporting**
- **PDF Reports**: Generate professional PDF reports with statistics
- **CSV Export**: Export filtered data to CSV format
- **Statistical Summary**: Include comprehensive statistics in reports
- **Print-ready Format**: Professional formatting for documentation

## 🚀 Quick Start

### 1. Launch the Application
- **Windows**: Double-click `SpringFrameworkDemo.exe`
- **macOS**: Double-click `SpringFrameworkDemo.app`
- **Java**: `java -jar spring-framework-demo-1.0.0.jar`

### 2. Load Sample Data
The application includes sample DTC data files:
- `sample_dtc_data.csv` - CSV format with 15 realistic DTCs
- `sample_dtc_data.json` - JSON format with automotive DTCs

### 3. Basic Operations
1. **Load File**: Click "Load File" and select CSV or JSON
2. **Search**: Type in search box to filter by code/description
3. **Filter**: Use status filter and "Active Only" checkbox
4. **Export**: Click "Export PDF" to generate reports

## 📊 Sample Data Format

### CSV Format
```csv
Code,Description,Status,Possible Cause,System,Severity,Timestamp
P0300,Random/Multiple Cylinder Misfire Detected,Active,Faulty spark plugs or ignition coils,Engine,High,2025-11-01 08:30
P0171,System Too Lean (Bank 1),Active,Vacuum leak or faulty MAF sensor,Fuel System,Medium,2025-11-01 09:15
```

### JSON Format
```json
{
  "dtcCodes": [
    {
      "code": "P0300",
      "description": "Random/Multiple Cylinder Misfire Detected",
      "status": "Active",
      "possibleCause": "Faulty spark plugs or ignition coils",
      "system": "Engine",
      "severity": "High",
      "timestamp": "2025-11-01 08:30"
    }
  ]
}
```

## 🛠️ Technical Stack & Architecture

This project showcases proficiency in modern Java development practices:

- **Frontend**: JavaFX 21.0.1 with FXML (MVC Architecture)
- **Backend**: Spring Boot 3.2.0 / Spring Framework (Dependency Injection)
- **Build Tool**: Maven 3.9.11 (Multi-module project structure)
- **PDF Generation**: iText 5.5.13.3 (Document processing)
- **CSV Processing**: OpenCSV 5.9 (Data parsing & validation)
- **JSON Processing**: Jackson 2.15.2 (REST API ready)
- **Testing**: JUnit 5 (Unit & Integration tests)
- **Distribution**: JPackage & Launch4j (Cross-platform deployment)
- **Version Control**: Git with professional commit practices
- **Java Version**: Java 17+ (Modern language features)

### 🏗️ **Software Architecture Highlights**
- **Clean Architecture**: Clear separation of concerns (Model-View-Controller)
- **Dependency Injection**: Spring Framework for loose coupling
- **Service Layer Pattern**: Business logic encapsulation
- **Observer Pattern**: Real-time UI updates and filtering
- **Factory Pattern**: PDF export service implementation
- **Exception Handling**: Comprehensive error management
- **Async Processing**: Non-blocking file operations

## 📦 Installation & Distribution

### For End Users (No Java Required)

#### Windows
1. Download `SpringFrameworkDemo.exe` (18MB)
2. Double-click to run - no installation needed

#### macOS
1. Download `SpringFrameworkDemo-macOS.zip` (89MB)
2. Extract and move to Applications folder
3. Double-click to run

#### Universal (Any Platform with Java)
1. Download `spring-framework-demo-1.0.0.jar` (18MB)
2. Run: `java -jar spring-framework-demo-1.0.0.jar`

## 🔧 Development

### Building from Source
```bash
# Compile the application
mvn clean compile

# Run tests
mvn test

# Run the application
mvn javafx:run

# Build distributable packages
mvn clean package
./create-macos-app.sh
./create-distribution.sh
```

## 🐛 Troubleshooting

### "Application Won't Start"
- **macOS**: Right-click → Open → Open Anyway (first time only)
- **Windows**: Check antivirus software isn't blocking the executable
- **Java**: Ensure Java 17+ is installed: `java -version`

---

## 👨‍💻 **About the Developer**

**Tejas Patil** - Vehicle Diagnostics Software Engineer  

This project demonstrates specialized expertise in automotive software development:
- ✅ **Automotive Diagnostics Systems** (DTC Management, ECU Communication)
- ✅ **Enterprise Java Development** (Spring Framework, Maven, JUnit)
- ✅ **Desktop Application Development** (JavaFX, FXML, UI/UX Design)
- ✅ **Vehicle Communication Protocols** (OBD-II, CAN Bus, UDS Standards)
- ✅ **Diagnostic Data Processing** (CSV/JSON Parsing, Real-time Analysis)
- ✅ **Cross-platform Automotive Tools** (Windows .exe, macOS .app, Universal JAR)
- ✅ **Professional Development Practices** (Git, Documentation, Testing)
- ✅ **Modern Java Features** (Java 17+, Streams, Lambda Expressions)

### 🎯 **Automotive Software Engineering Achievements**
- Built complete diagnostic trouble code management system from scratch
- Implemented industry-standard DTC status lifecycle management
- Created professional automotive reporting tools with PDF generation
- Designed user-friendly interface for automotive technicians
- Integrated multiple data formats commonly used in automotive diagnostics
- Followed automotive software development best practices
- Comprehensive error handling for mission-critical diagnostic operations

**Built with ❤️ for automotive professionals by a Vehicle Diagnostics Software Engineer**

---

*Specialized in automotive diagnostic systems and vehicle communication protocols*  
*Ready to contribute to cutting-edge automotive software development teams!*
