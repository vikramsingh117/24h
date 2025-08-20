package com.ecommerce.reader;

import com.ecommerce.event.Event;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventReader {
    private final ObjectMapper objectMapper;

    public List<Event> readEventsFromFile(String filePath) throws IOException {
        List<Event> events = new ArrayList<>();
        List<String> lines = Files.readAllLines(Path.of(filePath));
        
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                Event event = objectMapper.readValue(line, Event.class);
                events.add(event);
            }
        }
        
        return events;
    }
} 