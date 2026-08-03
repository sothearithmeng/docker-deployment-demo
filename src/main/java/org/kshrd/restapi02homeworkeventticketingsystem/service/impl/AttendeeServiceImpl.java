package org.kshrd.restapi02homeworkeventticketingsystem.service.impl;

import lombok.AllArgsConstructor;
import org.kshrd.restapi02homeworkeventticketingsystem.exception.NotFoundException;
import org.kshrd.restapi02homeworkeventticketingsystem.model.Attendee;
import org.kshrd.restapi02homeworkeventticketingsystem.dto.request.AttendeeRequest;
import org.kshrd.restapi02homeworkeventticketingsystem.repository.AttendeeRepository;
import org.kshrd.restapi02homeworkeventticketingsystem.service.AttendeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {

    private final AttendeeRepository attendeeRepository;

    @Override
    public Attendee addNewAttendee(AttendeeRequest attendeeRequest) {
        return attendeeRepository.addNewAttendee(attendeeRequest);
    }

    @Override
    public Attendee findAttendeeById(Long attendeeId) {
        Attendee attendee = attendeeRepository.findAttendeeById(attendeeId);
        if (attendee == null){
            throw new NotFoundException("The attendee id " + attendeeId + " has not been founded.");
        }
        return attendee;
    }

    @Override
    public Attendee updateAttendeeById(Long attendeeId, AttendeeRequest attendeeRequest) {
        findAttendeeById(attendeeId);
        return attendeeRepository.updateAttendeeById(attendeeId, attendeeRequest);
    }

    @Override
    public void deleteAttendeeById(Long attendeeId) {
        findAttendeeById(attendeeId);
        attendeeRepository.deleteAttendeeById(attendeeId);
    }

    @Override
    public List<Attendee> findAllAttendees(Long offset, Long limit) {
        offset = (offset - 1) * limit;
        return attendeeRepository.findAllAttendees(offset, limit);
    }
}
