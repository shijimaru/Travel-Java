package com.shijimaru.travel.persistence.repository;

import com.shijimaru.travel.persistence.entity.TripEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository extends JpaRepository<TripEntity, Long> {}
