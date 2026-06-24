package com.example.visitorcounter.service;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Tracks the number of visitors. The count is persisted to a small text file so
 * that it survives application restarts.
 */
@Service
public class VisitorCounterService {

    private static final Logger log = LoggerFactory.getLogger(VisitorCounterService.class);

    private final AtomicLong count = new AtomicLong(0);
    private final Path storageFile;

    public VisitorCounterService(@Value("${visitor.counter.file:visitor-count.txt}") String storageFile) {
        this.storageFile = Path.of(storageFile);
    }

    /**
     * Loads any previously persisted count when the service starts.
     */
    @PostConstruct
    void loadFromDisk() {
        if (Files.exists(storageFile)) {
            try {
                String content = Files.readString(storageFile).trim();
                if (!content.isEmpty()) {
                    count.set(Long.parseLong(content));
                }
                log.info("Loaded visitor count {} from {}", count.get(), storageFile.toAbsolutePath());
            } catch (IOException | NumberFormatException e) {
                log.warn("Could not read visitor count from {}, starting at 0", storageFile.toAbsolutePath(), e);
            }
        }
    }

    /**
     * Increments the visitor count by one and returns the new value.
     */
    public long recordVisit() {
        long newValue = count.incrementAndGet();
        persist(newValue);
        return newValue;
    }

    /**
     * Returns the current visitor count without incrementing it.
     */
    public long getCount() {
        return count.get();
    }

    private synchronized void persist(long value) {
        try {
            Files.writeString(storageFile, Long.toString(value));
        } catch (IOException e) {
            log.warn("Could not persist visitor count to {}", storageFile.toAbsolutePath(), e);
        }
    }
}
