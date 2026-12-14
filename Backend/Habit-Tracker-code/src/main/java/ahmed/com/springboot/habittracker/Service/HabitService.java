package ahmed.com.springboot.habittracker.Service;

import ahmed.com.springboot.habittracker.dto.request.HabitDtoRequest;
import ahmed.com.springboot.habittracker.dto.request.HabitUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitDtoResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface HabitService {

    HabitDtoResponse createHabit(Long user_id ,HabitDtoRequest habitDtoRequest);

    HabitDtoResponse updateHabit(Long id, Long userId, HabitUpdateRequestDto request);

    HabitDtoResponse getHabitById(Long habitId , Long userId);

    Page<HabitDtoResponse> getAllHabits(Long userId, int page);

    void deleteHabitById(Long id);


}
