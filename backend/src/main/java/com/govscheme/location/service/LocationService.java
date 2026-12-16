package com.govscheme.location.service;

import com.govscheme.config.CacheConfig;
import com.govscheme.location.dto.LocationResponse;
import com.govscheme.location.repository.DistrictRepository;
import com.govscheme.location.repository.LocalityRepository;
import com.govscheme.location.repository.StateRepository;
import com.govscheme.location.repository.TalukaRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class LocationService {

    private final StateRepository states;
    private final DistrictRepository districts;
    private final TalukaRepository talukas;
    private final LocalityRepository localities;

    public LocationService(StateRepository states,
                           DistrictRepository districts,
                           TalukaRepository talukas,
                           LocalityRepository localities) {
        this.states = states;
        this.districts = districts;
        this.talukas = talukas;
        this.localities = localities;
    }

    @Cacheable(CacheConfig.STATES)
    public List<LocationResponse> getStates() {
        return states.findAllByOrderByNameAsc().stream()
                .map(s -> new LocationResponse(s.getId(), s.getName()))
                .toList();
    }

    @Cacheable(value = CacheConfig.DISTRICTS, key = "#stateId")
    public List<LocationResponse> getDistricts(Long stateId) {
        return districts.findByStateIdOrderByNameAsc(stateId).stream()
                .map(d -> new LocationResponse(d.getId(), d.getName()))
                .toList();
    }

    public List<LocationResponse> getTalukas(Long districtId) {
        return talukas.findByDistrictIdOrderByNameAsc(districtId).stream()
                .map(t -> new LocationResponse(t.getId(), t.getName()))
                .toList();
    }

    public List<LocationResponse> getLocalities(Long talukaId) {
        return localities.findByTalukaIdOrderByNameAsc(talukaId).stream()
                .map(l -> new LocationResponse(l.getId(), l.getName()))
                .toList();
    }
}