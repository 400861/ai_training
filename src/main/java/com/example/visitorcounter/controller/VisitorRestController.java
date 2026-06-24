package com.example.visitorcounter.controller;

import com.example.visitorcounter.service.VisitorCounterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * JSON API for reading the visitor count. Used by the page to refresh the
 * number without a full reload.
 */
@RestController
@RequestMapping("/api")
public class VisitorRestController {

    private final VisitorCounterService counterService;

    public VisitorRestController(VisitorCounterService counterService) {
        this.counterService = counterService;
    }

    /**
     * Returns the current count without incrementing it.
     */
    @GetMapping("/count")
    public Map<String, Long> count() {
        return Map.of("count", counterService.getCount());
    }
}
