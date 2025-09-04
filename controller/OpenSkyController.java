package com.samil.ucak.controller;

import com.samil.ucak.model.Flight;
import com.samil.ucak.service.OpenSkyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/opensky")
public class OpenSkyController {

    private final OpenSkyService openSkyService;

    public OpenSkyController(OpenSkyService openSkyService) {
        this.openSkyService = openSkyService;
    }

    @GetMapping("/flights")
    public ResponseEntity<List<Flight>> getFlights() {
        return ResponseEntity.ok(openSkyService.getFlights());
    }
}
