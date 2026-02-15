package com.example.HealthConnect.repository;

import com.example.HealthConnect.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
List<Schedule> findByDoctor(Doctor doctor);
List<Schedule> findByDoctorAndDate(Doctor doctor, LocalDate date);
List<Schedule> findByDoctorAndDateAndAvailableTrue(Doctor doctor,LocalDate date);

    @Query("SELECT s FROM Schedule s WHERE s.doctor = :doctor AND s.date = :date " +
            "AND ((s.startTime < :endTime AND s.endTime > :startTime))")
    Li

}
