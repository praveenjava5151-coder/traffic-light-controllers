package com.example.traffic;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/traffic")
public class TrafficController {

    private final TrafficLightEngine engine;

    public TrafficController(TrafficLightEngine engine) {
        this.engine = engine;
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> create(@PathVariable String id) {
        engine.createIntersection(id);
        return ResponseEntity.ok("Created");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<Direction, LightState>> state(@PathVariable String id) {
        return ResponseEntity.ok(engine.getState(id));
    }
}
