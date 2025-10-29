package com.theater.booking.service;

import com.theater.booking.entity.ShowTiming;
import com.theater.booking.exception.ResourceNotFoundException;
import com.theater.booking.repository.ShowTimingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowTimingService {

    private final ShowTimingRepository showTimingRepository;

    public List<ShowTiming> getAllShowTimings() {
        return showTimingRepository.findAll();
    }

    public ShowTiming findById(Long id) {
        return showTimingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Show timing not found with id: " + id));
    }

    public ShowTiming saveShowTiming(ShowTiming showTiming) {
        return showTimingRepository.save(showTiming);
    }
}
