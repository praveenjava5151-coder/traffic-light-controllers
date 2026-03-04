package com.example.traffic;

import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;

@Component
public class TrafficLightEngine {

    private final Map<String, Map<Direction, LightState>> intersections = new ConcurrentHashMap<>();
    private final TimingHistoryRepository repository;

    public TrafficLightEngine(TimingHistoryRepository repository) {
        this.repository = repository;
    }

    public void createIntersection(String id) {
        Map<Direction, LightState> state = new EnumMap<>(Direction.class);
        state.put(Direction.NORTH, LightState.GREEN);
        state.put(Direction.SOUTH, LightState.GREEN);
        state.put(Direction.EAST, LightState.RED);
        state.put(Direction.WEST, LightState.RED);
        intersections.put(id, state);
    }

    public Map<Direction, LightState> getState(String id) {
        return intersections.get(id);
    }

    public List<TimingHistory> getHistory(String id) {
        return repository.findByIntersectionId(id);
    }
}
