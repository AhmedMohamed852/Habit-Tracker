package ahmed.com.springboot.habittracker.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HabitLogDtoResponse {

    private Long id;

    private LocalDate logDate;

    private boolean completed;

}
