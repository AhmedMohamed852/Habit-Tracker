package ahmed.com.springboot.habittracker.Controller;

import ahmed.com.springboot.habittracker.Service.HabitLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/habit-logs")
@RequiredArgsConstructor
public class HabitLogController {

    //todo _________________ Constructor_Injection __________________

    private final HabitLogService habitLogService;


    //todo _________________ Endpoints_To_Implement __________________

    // 1. toggleLog         -> POST   /api/v1/habit-logs/toggle/{habitId}          (calls habitLogService.toggleLog)
    // 2. getLogsByHabitId  -> GET    /api/v1/habit-logs/habit/{habitId}           (calls habitLogService.getLogsByHabitId)
    // 3. getHabitHistory   -> GET    /api/v1/habit-logs/habit/{habitId}/history   (calls habitLogService.getHabitHistory)
    // 4. deleteLog         -> DELETE /api/v1/habit-logs/{id}                      (calls habitLogService.deleteLog)

}
