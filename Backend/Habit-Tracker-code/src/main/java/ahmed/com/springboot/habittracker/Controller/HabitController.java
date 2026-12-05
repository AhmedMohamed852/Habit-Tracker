package ahmed.com.springboot.habittracker.Controller;

//import ahmed.com.springboot.habittracker.Service.HabitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users/{userId}/habits")
@RequiredArgsConstructor
public class HabitController {

    //todo _________________ Constructor_Injection __________________

  //  private final HabitService habitService;


    //todo _________________ Endpoints_To_Implement __________________

    //todo 1. createHabit       -> POST   /api/v1/habits       (calls habitService.createHabit)


    //todo 2. updateHabit       -> PUT    /api/v1/habits/{id}  (calls habitService.updateHabit)


    //todo 3. getHabitById      -> GET    /api/v1/habits/{id}  (calls habitService.getHabitById)

    //todo 4. getAllHabits       -> GET    /api/v1/habits       (calls habitService.getAllHabits with userId & page)



    //todo 5. deleteHabitById   -> DELETE /api/v1/habits/{id}  (calls habitService.deleteHabitById)

}
