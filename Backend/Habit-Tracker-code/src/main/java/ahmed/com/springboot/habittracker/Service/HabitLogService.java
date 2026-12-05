package ahmed.com.springboot.habittracker.Service;

import ahmed.com.springboot.habittracker.dto.request.HabitHistoryRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitHistoryDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.HabitLogDtoResponse;
import org.springframework.data.domain.Page;

import java.time.LocalDate;

public interface HabitLogService {

    void  toggleLog(Long habitId);

    Page<HabitLogDtoResponse> getLogsByHabitId(Long habitId, int page);

    HabitHistoryDtoResponse getHabitHistory(HabitHistoryRequestDto requestDto,Integer page, Long habitId);

    void deleteLog(Long id);


}
