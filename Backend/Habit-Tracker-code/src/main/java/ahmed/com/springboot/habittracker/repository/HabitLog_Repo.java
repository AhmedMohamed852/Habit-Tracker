package ahmed.com.springboot.habittracker.repository;

import ahmed.com.springboot.habittracker.dto.response.HabitLogDtoResponse;
import ahmed.com.springboot.habittracker.model.entity.Habit;
import ahmed.com.springboot.habittracker.model.entity.HabitLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface HabitLog_Repo extends JpaRepository<HabitLog , Long> {

    Optional<HabitLog> findByHabitIdAndLogDate(Long habitId, LocalDate today);

    Page<HabitLog> findAllByHabitId(Long habitId, Pageable pageable);

    Page<HabitLog> findAllByHabitIdAndLogDateBetween(
            Long habitId,
            LocalDate from,
            LocalDate to,
            Pageable pageable
    );

    boolean existsByHabitId(Long habitId);

    Optional<HabitLog> findByIdAndHabitId(Long id, Long habitId);

    // Habit findAllByHabitId(Long habitId, Pageable pageable);

    //  Page<HabitLog> findAllByHabitId(Long habitId, Pageable pageable);
}


