package com.mishra.service;

import com.mishra.exception.AirportException;
import com.mishra.exception.CityException;
import com.mishra.payload.request.AirportRequest;
import com.mishra.payload.response.AirportResponse;

import java.util.List;

public interface AirportService {

    AirportResponse createAirport(AirportRequest request) throws AirportException, CityException;

    List<AirportResponse> createBulkAirports(List<AirportRequest> requests) throws AirportException, CityException;

    AirportResponse getAirportById(Long id);

    List<AirportResponse> getAllAirports();

    AirportResponse updateAirport(Long id, AirportRequest request) throws AirportException, CityException;

    void deleteAirport(Long id) throws AirportException;

    List<AirportResponse> getAirportsByCityId(Long cityId);

}
