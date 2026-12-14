package com.govscheme.location.controller;

import com.govscheme.location.dto.LocationResponse;
import com.govscheme.location.service.LocationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping("/states")
    public List<LocationResponse> states() {
        return locationService.getStates();
    }

    @GetMapping("/districts")
    public List<LocationResponse> districts(@RequestParam("stateId") Long stateId) {
        return locationService.getDistricts(stateId);
    }

    @GetMapping("/talukas")
    public List<LocationResponse> talukas(@RequestParam("districtId") Long districtId) {
        return locationService.getTalukas(districtId);
    }

    @GetMapping("/localities")
    public List<LocationResponse> localities(@RequestParam("talukaId") Long talukaId) {
        return locationService.getLocalities(talukaId);
    }
}