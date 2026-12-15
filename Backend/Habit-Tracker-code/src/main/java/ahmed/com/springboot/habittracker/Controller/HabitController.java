package ahmed.com.springboot.habittracker.Controller;

import ahmed.com.springboot.habittracker.Service.HabitService;
import ahmed.com.springboot.habittracker.dto.request.HabitCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.HabitUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/users/{userId}/habits")
@RequiredArgsConstructor
public class HabitController {

    //todo _________________ Constructor_Injection __________________

    private final HabitService habitService;


    //todo ___________________ Create New Habit _____________________
    @PostMapping  // ToDO ---> url = /api/v1/users/{userId}/habits
    public ResponseEntity<HabitDtoResponse> createNewHabit(@PathVariable Long userId ,
                                                         @RequestBody @Valid HabitCreateRequestDto habitDtoRequest) {
        HabitDtoResponse habitDtoResponse = habitService.createHabit(userId, habitDtoRequest);
        URI uri =  URI.create("/api/v1/users/" + userId +"/habits/" +habitDtoResponse.getId());
        return ResponseEntity.created(uri).body(habitDtoResponse);
    }




    //todo ___________________ Update Habit _____________________
    @PutMapping("/{habitId}")  // ToDO ---> url = /api/v1/users/{userId}/habits/{habitId}
    public ResponseEntity<HabitDtoResponse> updateHabit(@PathVariable Long userId ,@PathVariable Long habitId ,
                                                         @RequestBody @Valid HabitUpdateRequestDto habitUpdateRequestDto) {
        return ResponseEntity.ok(habitService.updateHabit(habitId , userId , habitUpdateRequestDto));
    }





    //todo ___________________ Get Habit ById _____________________
    @GetMapping("/{habitId}")  // ToDO ---> url = /api/v1/users/{userId}/habits/{habitId}
    public ResponseEntity<HabitDtoResponse> getHabitById(@PathVariable Long userId ,@PathVariable Long habitId) {
        return ResponseEntity.ok(habitService.getHabitById(habitId , userId));
    }





    //todo ___________________ get All Habits  _____________________
    @GetMapping  // ToDO ---> url = /api/v1/users/{userId}/habits?page=1
    public ResponseEntity<PageResponse<HabitDtoResponse>> getAllHabits(@PathVariable Long userId ,@RequestParam int page) {
        return ResponseEntity.ok(habitService.getAllHabits(userId , page));
    }





    //todo ___________________ Delete Habit ById  _____________________
    @DeleteMapping("/{habitId}")  // ToDO ---> url =  /api/v1/users/{userId}/habits/{habitId}
    public ResponseEntity<Void> deleteHabit(@PathVariable Long userId ,@PathVariable Long habitId) {
        habitService.deleteHabitById(habitId);
        return ResponseEntity.noContent().build();
    }



}
