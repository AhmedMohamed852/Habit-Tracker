package ahmed.com.springboot.habittracker.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HabitHistoryRequestDto {

//    @Positive
//    Integer page;

    @NotNull
    LocalDate from;

    @NotNull
    LocalDate to;

}
