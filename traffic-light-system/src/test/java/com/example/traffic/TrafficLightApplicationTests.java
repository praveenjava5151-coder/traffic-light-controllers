package com.example.traffic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TrafficLightApplicationTests {

    @Autowired
    private TrafficLightEngine engine;

    @Test
    void contextLoads() {
        assertNotNull(engine);
    }
}
