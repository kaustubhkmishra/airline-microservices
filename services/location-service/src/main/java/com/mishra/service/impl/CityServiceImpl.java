package com.mishra.service.impl;

import com.mishra.exception.CityException;
import com.mishra.mapper.CityMapper;
import com.mishra.model.City;
import com.mishra.payload.request.CityRequest;
import com.mishra.payload.response.CityResponse;
import com.mishra.repository.CityRepository;
import com.mishra.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public CityResponse createCity(CityRequest cityRequest) throws Exception {

        if (cityRepository.existsByCityCode(cityRequest.getCityCode())) {
            throw new CityException("City with code " + cityRequest.getCityCode() + " already exists.");
        }
        City city = CityMapper.toEntity(cityRequest);
        City savedCity = cityRepository.save(city);
        return CityMapper.toResponse(savedCity);
    }

    @Override
    public CityResponse getCityById(Long id) {

        City city = cityRepository.findById(id).orElseThrow(
                () -> new RuntimeException("City not found with id: " + id)
        );
        return CityMapper.toResponse(city);
    }

    @Override
    public CityResponse updateCity(Long id, CityRequest cityRequest) {
        City city = cityRepository.findById(id).orElseThrow(
                () -> new RuntimeException("City not found with id: " + id)
        );
        if (cityRepository.existsByCityCode(cityRequest.getCityCode())) {
            throw new RuntimeException("City with code " + cityRequest.getCityCode() + " already exists.");
        }
        City updatedCity = CityMapper.updateEntity(city, cityRequest);
        City savedCity = cityRepository.save(updatedCity);
        return CityMapper.toResponse(savedCity);
    }

    @Override
    public void deleteCity(Long id) {

        City city = cityRepository.findById(id).orElseThrow(
                () -> new RuntimeException("City not found with id: " + id)
        );
        cityRepository.delete(city);
    }

    @Override
    public Page<CityResponse> getAllCities(Pageable pageable) {
        return cityRepository.findAll(pageable).map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> searchCities(String keyword, Pageable pageable) {
        return cityRepository.searchByKeyword(keyword, pageable).map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> getCitiesByCountryCode(String countryCode, Pageable pageable) {
        return cityRepository.findByCountryCodeIgnoreCase(countryCode, pageable).map(CityMapper::toResponse);
    }

    @Override
    public boolean cityExists(String cityCode) {
        return cityRepository.existsByCityCode(cityCode);
    }

}
