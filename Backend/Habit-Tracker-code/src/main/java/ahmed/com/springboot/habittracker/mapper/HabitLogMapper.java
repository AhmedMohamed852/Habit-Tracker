package ahmed.com.springboot.habittracker.mapper;

import ahmed.com.springboot.habittracker.dto.response.HabitLogDtoResponse;
import ahmed.com.springboot.habittracker.model.entity.HabitLog;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring" , unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HabitLogMapper {

    HabitLogDtoResponse toDtoResponse (HabitLog habitLog);

}
