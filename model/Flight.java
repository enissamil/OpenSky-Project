package com.samil.ucak.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    private String icao24;     // uçak ID
    private String callsign;   // uçuş kodu
    private String originCountry;
    private Double longitude;
    private Double latitude;
    private Double altitude;
}
