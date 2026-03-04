package com.example.traffic;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TimingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String intersectionId;
    private String direction;
    private String state;
    private LocalDateTime changedAt;

    public TimingHistory() {}

    public TimingHistory(String intersectionId, String direction, String state, LocalDateTime changedAt) {
        this.intersectionId = intersectionId;
        this.direction = direction;
        this.state = state;
        this.changedAt = changedAt;
    }

    public Long getId() { return id; }
}
