package ahmed.com.springboot.habittracker.mapper;


import ahmed.com.springboot.habittracker.dto.request.HabitCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.HabitUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitDtoResponse;
import ahmed.com.springboot.habittracker.model.entity.Habit;
import org.mapstruct.*;

@Mapper(componentModel = "spring" , unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HabitMapper {

    Habit toEntity(HabitCreateRequestDto habitCreateRequestDto);

    HabitDtoResponse toDtoResponse(Habit habit);

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    void updateEntity(
            HabitUpdateRequestDto habitDtoRequest,
            @MappingTarget Habit habit
    );

}
