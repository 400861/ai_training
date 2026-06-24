package com.example.visitorcounter.controller;

import com.example.visitorcounter.service.VisitorCounterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Serves the Bootstrap-styled home page and records each visit.
 */
@Controller
public class VisitorController {

    private final VisitorCounterService counterService;

    public VisitorController(VisitorCounterService counterService) {
        this.counterService = counterService;
    }

    @GetMapping("/")
    public String home(Model model) {
        long count = counterService.recordVisit();
        model.addAttribute("count", count);
        return "index";
    }
}
