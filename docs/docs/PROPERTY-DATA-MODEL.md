# Property Data Model

## 1. Purpose

This document defines the standardized data structure for rental property records managed by Deutschland Wohnraum-Kompass.

The data model ensures consistency across property collection, storage, geospatial visualization, comparison, and price history analysis.

## 2. Property Identification

| Field | Data Type | Description |
|---|---|---|
| property_id | String | Unique property identifier |
| listing_url | String | Original advertisement URL |
| source_platform | String | Website or platform providing the listing |
| listing_status | String | Active, expired, rented, or unknown |
| first_seen_at | DateTime | Date the listing was first recorded |
| last_updated_at | DateTime | Date of the latest data update |

## 3. Location Information

| Field | Data Type | Description |
|---|---|---|
| country | String | Country name |
| city | String | City name |
| postal_code | String | Postal code (Postleitzahl) |
| district | String | District or neighborhood |
| street | String | Street name, if available |
| latitude | Float | Geographic latitude |
| longitude | Float | Geographic longitude |

Exact private addresses must not be published without authorization.

## 4. Rental and Financial Information

| Field | Data Type | Unit | Description |
|---|---|---|---|
| kaltmiete | Decimal | EUR/month | Base rent |
| nebenkosten | Decimal | EUR/month | Additional operating costs |
| warmmiete | Decimal | EUR/month | Total rent including additional costs |
| heating_costs | Decimal | EUR/month | Heating costs, if separately available |
| deposit | Decimal | EUR | Rental deposit (Kaution) |
| price_per_sqm | Decimal | EUR/m² | Base rent per square meter |

### Financial Validation Rules

- All monetary values must be non-negative.
- Currency must be EUR.
- Warm rent should normally equal base rent plus applicable additional costs.
- Missing values must remain null rather than being replaced with zero.
- Calculated values must be distinguishable from values reported by the original listing.

## 5. Property Characteristics

| Field | Data Type | Unit | Description |
|---|---|---|---|
| wohnflaeche | Decimal | m² | Living area |
| zimmer | Decimal | Rooms | Number of rooms |
| bedrooms | Integer | Count | Number of bedrooms, if available |
| bathrooms | Integer | Count | Number of bathrooms |
| floor | Integer | Floor | Apartment floor |
| total_floors | Integer | Count | Total building floors |
| property_type | String | - | Apartment, house, shared apartment, etc. |
| furnished | Boolean | - | Whether the property is furnished |
| kitchen | Boolean | - | Fitted kitchen availability |
| balcony | Boolean | - | Balcony availability |
| garden | Boolean | - | Garden availability |
| elevator | Boolean | - | Elevator availability |
| parking | Boolean | - | Parking availability |

## 6. Public Transportation Accessibility

| Field | Data Type | Unit | Description |
|---|---|---|---|
| nearest_station_name | String | - | Nearest public transport station |
| transport_type | String | - | U-Bahn, S-Bahn, Tram, Bus, or Train |
| distance_to_station | Decimal | meters | Distance to nearest station |
| walking_time | Integer | minutes | Estimated walking time |
| transport_lines | Array | - | Available transport lines |

## 7. Price History

Each recorded price change should be stored as a separate historical entry.

| Field | Data Type | Description |
|---|---|---|
| property_id | String | Related property identifier |
| recorded_at | DateTime | Date of observation |
| kaltmiete | Decimal | Recorded base rent |
| nebenkosten | Decimal | Recorded additional costs |
| warmmiete | Decimal | Recorded total rent |
| source_url | String | Source advertisement URL |

Historical records must not be overwritten when a new price is observed.

## 8. Data Quality and Validation

- Every property must have a unique identifier.
- Monetary values must use EUR.
- Living area must be greater than zero when provided.
- Geographic coordinates must be within valid latitude and longitude ranges.
- Dates must use ISO 8601 format.
- Unknown or unavailable information must be represented as null.
- Original listing values and calculated values must be distinguishable.
- Duplicate listings should be identified before creating separate property records.

## 9. Data Privacy

- Private research notes must remain in the private repository.
- Personal contact information must not be published.
- Exact addresses should only be stored when necessary and appropriately protected.
- Public map data must not expose confidential information.
- API credentials and access tokens must never be committed to Git repositories.

## 10. Future Extensions

The data model may later include:

- Energy efficiency rating (Energieeffizienzklasse).
- Heating system (Heizungsart).
- Energy consumption (Energieverbrauch).
- Internet availability.
- Noise levels.
- Nearby supermarkets and essential services.
- Estimated commuting time to workplaces or Ausbildung locations.
- Individual property evaluation scores.

## 11. Version

**Data Model Version:** 1.0

**Project:** Deutschland Wohnraum-Kompass

**Status:** Initial Specification
