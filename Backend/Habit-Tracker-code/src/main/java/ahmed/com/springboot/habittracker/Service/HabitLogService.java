package ahmed.com.springboot.habittracker.Service;

import ahmed.com.springboot.habittracker.dto.request.HabitHistoryRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitHistoryDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.HabitLogDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.PageResponse;

import java.time.LocalDate;

public interface HabitLogService {

    HabitLogDtoResponse  toggleLog(Long habitId);

    PageResponse<HabitLogDtoResponse> getLogsByHabitId(Long habitId, int page);

   HabitHistoryDtoResponse getHabitHistory(HabitHistoryRequestDto requestDto,Integer page, Long habitId);

    void deleteLog(Long id, Long habitId);


}
