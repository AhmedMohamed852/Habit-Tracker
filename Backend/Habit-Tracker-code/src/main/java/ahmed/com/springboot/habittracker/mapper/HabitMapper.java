package ahmed.com.springboot.habittracker.mapper;


import ahmed.com.springboot.habittracker.dto.request.HabitDtoRequest;
import ahmed.com.springboot.habittracker.dto.request.HabitUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.UserUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitDtoResponse;
import ahmed.com.springboot.habittracker.model.entity.Habit;
import ahmed.com.springboot.habittracker.model.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring" , unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HabitMapper {

    Habit toEntity (HabitDtoRequest habitDtoRequest);
    Habit toEntity (HabitDtoResponse habitDtoResponse);

    HabitDtoRequest toDto_Request (Habit habit);

    HabitDtoResponse toDto_Response (Habit habit);

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    HabitDtoResponse updateEntity(
            HabitUpdateRequestDto habitDtoRequest,
            @MappingTarget Habit habit
    );

}
