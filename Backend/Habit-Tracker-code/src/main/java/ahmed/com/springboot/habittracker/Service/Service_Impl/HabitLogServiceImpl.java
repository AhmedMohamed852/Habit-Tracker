package ahmed.com.springboot.habittracker.Service.Service_Impl;

import ahmed.com.springboot.habittracker.CustomExceptions.*;
import ahmed.com.springboot.habittracker.Service.HabitLogService;
import ahmed.com.springboot.habittracker.dto.request.HabitHistoryRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitHistoryDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.HabitLogDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.PageResponse;
import ahmed.com.springboot.habittracker.mapper.HabitLogMapper;
import ahmed.com.springboot.habittracker.mapper.HabitMapper;
import ahmed.com.springboot.habittracker.model.entity.Habit;
import ahmed.com.springboot.habittracker.model.entity.HabitLog;
import ahmed.com.springboot.habittracker.repository.HabitLog_Repo;
import ahmed.com.springboot.habittracker.repository.Habit_Repo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HabitLogServiceImpl implements HabitLogService {

    //todo _________________ Constructor_Injection  __________________

    private final HabitLog_Repo habitLogRepo;
    private final Habit_Repo habitRepo;
    private final HabitMapper habitMapper;
    private final HabitLogMapper habitLogMapper;






    //todo ___________________ toggleLog _____________________
    @Override
    @Transactional
    public HabitLogDtoResponse toggleLog(Long habitId) {

        validateId(habitId);

        Habit habit = habitRepo.findById(habitId).orElseThrow(HabitNotFoundException::new);

        //TODO Fix => Habit habit = habitRepo.findByIdAndUserId(habitId, userId).orElseThrow(HabitNotFoundException::new);

        LocalDate today = LocalDate.now();

        Optional<HabitLog> existingLog  = habitLogRepo.findByHabitIdAndLogDate(habitId, today);

        HabitLog habitLog;
        if(existingLog.isPresent()) {
            habitLog = existingLog.get();

                habitLog.setCompleted(!habitLog.isCompleted());

            // save automatically =>     @Transactional
            }else {
            habitLog = new HabitLog();
                habitLog.setLogDate(today);
                habitLog.setCompleted(true);
                habitLog.setHabit(habit);

                habitLogRepo.save(habitLog);
        }
        return habitLogMapper.toDtoResponse(habitLog);
    }


    //todo ___________________ Get_Logs_By_Habit_Id _____________________
    @Override
    @Transactional(readOnly = true)
    public PageResponse<HabitLogDtoResponse> getLogsByHabitId(Long habitId, int page) {

        validateId(habitId);

        validatePageNumber(page);

        Pageable pageable = PageRequest.of(page - 1, 5, Sort.by("id").descending());

        Page<HabitLogDtoResponse> habitLogs = habitLogRepo
                .findAllByHabitId(habitId, pageable)
                .map(habitLogMapper::toDtoResponse);


        return PageResponse.from(habitLogs);

    }


    //todo ___________________ Get_Habit_History _____________________
    @Override
    @Transactional(readOnly = true)
    public HabitHistoryDtoResponse getHabitHistory(HabitHistoryRequestDto requestDto,Integer page, Long habitId)
    {
        validateId(habitId);
        validatePageNumber(page);

        Habit habit = habitRepo.findById(habitId).orElseThrow(HabitNotFoundException::new);

        if(requestDto.getTo().isBefore(requestDto.getFrom()))
        {
            throw new DateNotValidException();
        }


        Pageable pageable = PageRequest.
                of(page - 1, 5, Sort.by("logDate").descending()
                        .and(Sort.by("id").descending()));

        Page<HabitLog> habitLogs = habitLogRepo.
                findAllByHabitIdAndLogDateBetween(habitId , requestDto.getFrom(), requestDto.getTo(), pageable);


        HabitHistoryDtoResponse dtoResponse = new HabitHistoryDtoResponse();


        Page<HabitLogDtoResponse> mappedLogs = habitLogs.map(habitLogMapper::toDtoResponse);

        dtoResponse.setHabitDto(habitMapper.toDto_Response(habit));

        dtoResponse.setHabitLogDto(PageResponse.from(mappedLogs));

        return dtoResponse;
    }


    //todo ___________________ DeleteLogBy-Id _____________________
    @Override
    @Transactional
    public void deleteLog(Long id , Long habitId) {
        validateId(id);

        HabitLog habitLog = habitLogRepo.findByIdAndHabitId(id ,habitId).orElseThrow(HabitLogNotFoundException::new);

        habitLogRepo.delete(habitLog);
    }



    //todo ___________________ Validation_____________________

    private void validateId(Long id) {
        if(Objects.isNull(id)) {
            throw new IdIsNullFoundException();
        }
    }


    private void validatePageNumber(Integer page) {
        if (Objects.isNull(page) || page < 1 ) {
            throw new InvalidPageNumberException();
        }
    }


}
