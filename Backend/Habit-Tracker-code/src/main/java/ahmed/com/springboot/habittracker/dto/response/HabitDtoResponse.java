package ahmed.com.springboot.habittracker.dto.response;

import ahmed.com.springboot.habittracker.model.enums.HabitFrequency;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HabitDtoResponse {

    private Long id;

    private String name ;

    private String description;

    private LocalDate didLine;

    private HabitFrequency frequency;
}
