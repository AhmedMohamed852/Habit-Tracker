package ahmed.com.springboot.habittracker.Service;

import ahmed.com.springboot.habittracker.dto.request.HabitCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.HabitUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.PageResponse;

public interface HabitService {

    HabitDtoResponse createHabit(Long user_id ,HabitCreateRequestDto habitDtoRequest);

    HabitDtoResponse updateHabit(Long id, Long userId, HabitUpdateRequestDto request);

    HabitDtoResponse getHabitById(Long habitId , Long userId);

    PageResponse<HabitDtoResponse> getAllHabits(Long userId, int page);

    void deleteHabitById(Long id);


}
