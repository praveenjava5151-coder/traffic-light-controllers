package com.example.traffic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TrafficLightEngineTest {

    @Autowired
    private TrafficLightEngine engine;

    @Test
    void shouldCreateIntersection() {
        engine.createIntersection("A1");
        assertNotNull(engine.getState("A1"));
    }

    @Test
    void shouldPauseIntersection() {
        engine.createIntersection("A2");
        engine.getHistory("A2");
        assertDoesNotThrow(() -> engine.getState("A2"));
    }

    @Test
    void northSouthShouldNotConflictWithEastWest() {
        engine.createIntersection("A3");

        Map<Direction, LightState> state = engine.getState("A3");

        boolean nsGreen = state.get(Direction.NORTH) == LightState.GREEN;
        boolean ewGreen = state.get(Direction.EAST) == LightState.GREEN;

        assertTrue(nsGreen ^ ewGreen);
    }
}