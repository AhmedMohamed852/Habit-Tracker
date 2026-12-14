package ahmed.com.springboot.habittracker.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HabitHistoryDtoResponse  {

    HabitDtoResponse habitDto;

    PageResponse<HabitLogDtoResponse> habitLogDto;

}
