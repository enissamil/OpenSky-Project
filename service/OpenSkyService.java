package com.samil.ucak.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.samil.ucak.model.Flight;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class OpenSkyService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<Flight> getFlights() {
        String url = "https://opensky-network.org/api/states/all";
        String response = restTemplate.getForObject(url, String.class);

        List<Flight> flights = new ArrayList<>();

        try {
            JsonNode root = objectMapper.readTree(response);
            JsonNode states = root.path("states");

            if (states.isArray()) {
                for (JsonNode node : states) {
                    if (flights.size() >= 100) break; // sadece 100 uçuş al

                    String icao24 = node.get(0).asText();
                    String callsign = node.get(1).asText("");
                    String originCountry = node.get(2).asText("");
                    Double longitude = node.get(5).isNull() ? null : node.get(5).asDouble();
                    Double latitude = node.get(6).isNull() ? null : node.get(6).asDouble();
                    Double altitude = node.get(7).isNull() ? null : node.get(7).asDouble();

                    if (longitude != null && latitude != null) {
                        flights.add(new Flight(icao24, callsign, originCountry, longitude, latitude, altitude));
                    }
                }
            }
        } catch (JsonProcessingException e) {
            log.warn("OpenSky JSON parse hatası: {}", e.getMessage());
        }

        return flights;
    }

}
