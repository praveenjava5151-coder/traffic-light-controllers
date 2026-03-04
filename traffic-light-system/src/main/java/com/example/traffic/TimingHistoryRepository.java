package com.example.traffic;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TimingHistoryRepository extends JpaRepository<TimingHistory, Long> {
    List<TimingHistory> findByIntersectionId(String intersectionId);
}
