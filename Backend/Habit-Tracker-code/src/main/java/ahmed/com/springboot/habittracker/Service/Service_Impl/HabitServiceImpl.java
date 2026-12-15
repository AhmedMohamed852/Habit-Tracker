package ahmed.com.springboot.habittracker.Service.Service_Impl;

import ahmed.com.springboot.habittracker.CustomExceptions.*;
import ahmed.com.springboot.habittracker.Service.HabitService;
import ahmed.com.springboot.habittracker.Service.UserService;
import ahmed.com.springboot.habittracker.dto.request.HabitCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.HabitUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.PageResponse;
import ahmed.com.springboot.habittracker.mapper.HabitMapper;
import ahmed.com.springboot.habittracker.model.entity.Habit;
import ahmed.com.springboot.habittracker.model.entity.User;
import ahmed.com.springboot.habittracker.repository.Habit_Repo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
@RequiredArgsConstructor
public class HabitServiceImpl implements HabitService {

    //todo _________________ Constructor_Injection  __________________

    private final HabitMapper habitMapper;
    private final UserService userService;
    private final Habit_Repo habitRepo;






    //todo ___________________ Creat_New_Habit _____________________
    @Override
    @Transactional
    public HabitDtoResponse createHabit(Long user_id ,  HabitCreateRequestDto habitDtoRequest) {

        if(Objects.isNull(user_id)) {
            throw new UserNotFoundException();
        }

        User currentUser = userService.getUserReferenceById(user_id);

        Habit habit = habitMapper.toEntity(habitDtoRequest);
        habit.setUser(currentUser);

       return habitMapper.toDtoResponse(habitRepo.save(habit));
    }


    //todo ___________________ Update_Habit ________________________
    @Override
    @Transactional
    public HabitDtoResponse  updateHabit(Long id, Long userId, HabitUpdateRequestDto request) {

//        Habit habit = habitRepo.findByIdAndUser_Id(habitDtoRequest.getId() ,habitDtoRequest.getUser_id())
//                            .orElseThrow(HabitNotFoundException::new);

        Habit habit = habitRepo.findByIdAndUserId(id ,userId)
                            .orElseThrow(HabitNotFoundException::new);

        habitMapper.updateEntity(request , habit);
        return habitMapper.toDtoResponse(habit);
    }



    //todo ___________________ Get_Habit_ById ________________________
    @Override
    @Transactional(readOnly = true)
    public HabitDtoResponse getHabitById(Long habitId , Long userId) {
       return habitMapper.toDtoResponse(habitRepo.findByIdAndUserId(habitId ,userId)
                        .orElseThrow(HabitNotFoundException::new));
    }


    //todo ___________________ Get_All-Habit_ById ________________________
    @Override
    @Transactional(readOnly = true)
    public PageResponse<HabitDtoResponse> getAllHabits(Long userId, int page) {

        if (page < 1) {
            throw new InvalidPageNumberException();
        }

        Pageable pageable = PageRequest.of(page - 1, 5, Sort.by("id").descending());

        Page<HabitDtoResponse> habits = habitRepo.findAllByUserId(userId, pageable)
                .map(habitMapper::toDtoResponse);

        return PageResponse.from(habits);
    }


    //todo ___________________ delete_Habit_ById ________________________
    @Override
    @Transactional
    public void deleteHabitById(Long id) {
        if(!habitRepo.existsById(id)) {
            throw new HabitNotFoundException();
        }
        habitRepo.deleteById(id);
    }
}
