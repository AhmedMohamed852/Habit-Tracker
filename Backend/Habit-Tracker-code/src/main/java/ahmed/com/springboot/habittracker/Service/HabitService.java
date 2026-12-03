package ahmed.com.springboot.habittracker.Service;

import ahmed.com.springboot.habittracker.dto.request.HabitDtoRequest;
import ahmed.com.springboot.habittracker.dto.request.HabitUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitDtoResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface HabitService {

    void createHabit(HabitDtoRequest habitDtoRequest);

    void updateHabit(Long id, Long userId, HabitUpdateRequestDto request);

    HabitDtoResponse getHabitById(Long id);

    Page<HabitDtoResponse> getAllHabits(Long userId, int page);

    void deleteHabitById(Long id);


}
