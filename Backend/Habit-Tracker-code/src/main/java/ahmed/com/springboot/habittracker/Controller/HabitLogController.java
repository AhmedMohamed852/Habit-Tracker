package ahmed.com.springboot.habittracker.Controller;

import ahmed.com.springboot.habittracker.Service.HabitLogService;
import ahmed.com.springboot.habittracker.dto.request.HabitHistoryRequestDto;
import ahmed.com.springboot.habittracker.dto.response.HabitHistoryDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.HabitLogDtoResponse;
import ahmed.com.springboot.habittracker.dto.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/habits/{habitId}")
@RequiredArgsConstructor
public class HabitLogController {

    //todo _________________ Constructor_Injection __________________

    private final HabitLogService habitLogService;


    //todo ___________________ Toggle Habit Log _____________________
    @PostMapping("/logs")  // url = /api/v1/habits/{habitId}/logs
    public ResponseEntity<HabitLogDtoResponse> toggleLog(@PathVariable Long habitId) {
        return ResponseEntity.ok(habitLogService.toggleLog(habitId));
    }


    //todo ___________________ Get Logs By Habit Id _____________________
    @GetMapping("/logs")  // url = /api/v1/habits/{habitId}/logs?page=1
    public ResponseEntity<PageResponse<HabitLogDtoResponse>> getLogsByHabitId(@PathVariable Long habitId,
                                                                              @RequestParam int page) {
        return ResponseEntity.ok(habitLogService.getLogsByHabitId(habitId, page));
    }


    //todo ___________________ Get Habit History _____________________
    @GetMapping("/logs/history")  // url = /api/v1/habits/{habitId}/logs/history?page=1&from=2026-12-01&to=2026-12-14
    public ResponseEntity<HabitHistoryDtoResponse> getHabitHistory(@PathVariable Long habitId,
                                                                   @RequestParam int page,
                                                                   @ModelAttribute @Valid HabitHistoryRequestDto requestDto) {
        return ResponseEntity.ok(habitLogService.getHabitHistory(requestDto, page, habitId));
    }


    //todo ___________________ Delete Habit Log _____________________
    @DeleteMapping("/logs/{logId}")  // url = /api/v1/habits/{habitId}/logs/{logId}
    public ResponseEntity<Void> deleteLog(@PathVariable Long habitId , @PathVariable Long logId) {
        habitLogService.deleteLog(logId , habitId);
        return ResponseEntity.noContent().build();
    }

}
