package ahmed.com.springboot.habittracker.repository;

import ahmed.com.springboot.habittracker.model.entity.Habit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface Habit_Repo extends JpaRepository<Habit, Long> {

    List<Habit> findAllByUserId(Long userId);

    Page<Habit> findAllByUserId(Long userId, Pageable pageable);

//    Optional<Habit> findByIdAndUser_Id(Long id, Long userId);
    Optional<Habit> findByIdAndUserId(Long id, Long userId);
}
