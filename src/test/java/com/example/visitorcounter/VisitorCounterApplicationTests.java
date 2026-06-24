package com.example.visitorcounter;

import com.example.visitorcounter.service.VisitorCounterService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class VisitorCounterApplicationTests {

    @Autowired
    private VisitorCounterService counterService;

    @Test
    void contextLoads() {
        assertNotNull(counterService);
    }

    @Test
    void recordVisitIncrementsCount() {
        long before = counterService.getCount();
        long after = counterService.recordVisit();
        assertEquals(before + 1, after);
    }
}
