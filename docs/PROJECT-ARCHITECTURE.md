# Project Architecture

## 1. Overview

Deutschland Wohnraum-Kompass is a modular platform designed to support rental housing research and decision-making across Germany.

The system combines housing data management, geospatial visualization, and analytical tools.

## 2. System Architecture

The project is divided into two main components:

### 2.1 Wohnraum-Verwaltung

Private repository responsible for:

- Managing rental property records.
- Storing property details and rental prices.
- Maintaining historical price changes.
- Recording personal research and evaluation notes.
- Organizing collected housing information.

### 2.2 Wohnraum-Kartierung

Public repository responsible for:

- Interactive housing map.
- Geospatial data processing.
- Property visualization.
- Location-based analysis.
- Rental property comparison.
- Public application documentation.

## 3. Technology Stack

| Component | Technology |
|---|---|
| Programming | Python |
| Interactive Maps | Leaflet |
| Geographic Data | GeoJSON |
| Map Data | OpenStreetMap |
| Version Control | Git |
| Repository Hosting | GitHub |
| Automation | GitHub Actions |
| Web Hosting | GitHub Pages |

## 4. Property Data Model

The planned property data structure includes:

- Property ID
- Listing URL
- City
- Address (when publicly available)
- Latitude and Longitude
- Cold Rent (Kaltmiete)
- Additional Costs (Nebenkosten)
- Warm Rent (Warmmiete)
- Living Area (Wohnfläche)
- Number of Rooms (Zimmer)
- Available Features
- Public Transportation Accessibility
- Listing Date
- Last Updated Date

## 5. Geospatial Analysis

The platform will use geographic coordinates to:

- Display properties on an interactive map.
- Analyze proximity to public transportation.
- Compare locations.
- Support location-based housing decisions.

## 6. Privacy and Security

Private housing records and personal research must remain separate from the public mapping repository.

Sensitive information, API credentials, and access tokens must never be committed to public repositories.

Public data collection must respect the terms of service and access policies of the relevant data providers.

## 7. Development Roadmap

### Phase 1 – Foundation
- Establish repository structure.
- Define project documentation.
- Define the property data model.

### Phase 2 – Data Management
- Implement structured property records.
- Develop data validation tools.

### Phase 3 – Interactive Mapping
- Integrate OpenStreetMap.
- Develop the Leaflet-based map.
- Display property markers.

### Phase 4 – Analysis
- Implement property comparison.
- Develop transportation accessibility analysis.
- Introduce rental price history.

### Phase 5 – Automation
- Implement permitted data update workflows.
- Introduce scheduled processing with GitHub Actions.

## 8. Project Status

Initial architecture and documentation phase.

**Status:** Under Development.
