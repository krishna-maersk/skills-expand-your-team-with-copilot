package com.theater.booking.controller;

import com.theater.booking.entity.ShowTiming;
import com.theater.booking.service.ShowTimingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
@Tag(name = "Show Timings", description = "Endpoints for managing show timings")
public class ShowTimingController {

    private final ShowTimingService showTimingService;

    @GetMapping
    @Operation(summary = "Get all show timings", description = "Returns a list of all available show timings")
    public ResponseEntity<List<ShowTiming>> getAllShowTimings() {
        return ResponseEntity.ok(showTimingService.getAllShowTimings());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get show timing by ID", description = "Returns details of a specific show timing")
    public ResponseEntity<ShowTiming> getShowTimingById(@PathVariable Long id) {
        return ResponseEntity.ok(showTimingService.findById(id));
    }
}
