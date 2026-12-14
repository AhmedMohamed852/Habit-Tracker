package ahmed.com.springboot.habittracker.mapper;

import ahmed.com.springboot.habittracker.dto.response.HabitLogDtoResponse;
import ahmed.com.springboot.habittracker.model.entity.HabitLog;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.domain.Page;

import java.util.List;


@Mapper(componentModel = "spring" , unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HabitLogMapper {

    //HabitLog To_habitLogEntity (HabitLogDto habitLogDto);

    //HabitLogDto To_habitLogDto (HabitLog habitLog);

    HabitLogDtoResponse toDtoResponse (HabitLog habitLog);

    List<HabitLogDtoResponse> toDtoResponse (Page<HabitLog> habitLog);

   // Page<HabitLogDtoResponse> toDtoResponse (Page<HabitLog> habitLog);

}
