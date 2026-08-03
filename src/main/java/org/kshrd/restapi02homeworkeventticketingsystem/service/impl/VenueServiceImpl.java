package org.kshrd.restapi02homeworkeventticketingsystem.service.impl;

import lombok.AllArgsConstructor;
import org.kshrd.restapi02homeworkeventticketingsystem.exception.NotFoundException;
import org.kshrd.restapi02homeworkeventticketingsystem.model.Venue;
import org.kshrd.restapi02homeworkeventticketingsystem.dto.request.VenueRequest;
import org.kshrd.restapi02homeworkeventticketingsystem.repository.VenueRepository;
import org.kshrd.restapi02homeworkeventticketingsystem.service.VenueService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    @Override
    public Venue addNewVenue(VenueRequest venueRequest) {
        return venueRepository.addNewVenue(venueRequest);
    }

    @Override
    public Venue findVenueById(Long venueId) {
        Venue venue = venueRepository.findVenueById(venueId);
        if (venue == null) {
            throw new NotFoundException("The venue id " + venueId + " has not been founded.");
        }
        return venue;
    }

    @Override
    public Venue updateVenueById(Long venueId, VenueRequest venueRequest) {
        findVenueById(venueId);
        return venueRepository.updateVenueById(venueId, venueRequest);
    }

    @Override
    public void deleteVenueById(Long venueId) {
        findVenueById(venueId);
        venueRepository.deleteVenueById(venueId);
    }

    @Override
    public List<Venue> findAllVenues(Long offset, Long limit) {
        offset = (offset - 1) * limit;
        return venueRepository.findAllVenues(offset, limit);
    }
}
