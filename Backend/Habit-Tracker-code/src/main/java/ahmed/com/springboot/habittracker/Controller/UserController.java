package ahmed.com.springboot.habittracker.Controller;

import ahmed.com.springboot.habittracker.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    //todo _________________ Constructor_Injection __________________

    private final UserService userService;


    //todo _________________ Endpoints_To_Implement __________________

    // 1. createUser        -> POST   /api/v1/users        (calls userService.creatUser)
    // 2. getUserById       -> GET    /api/v1/users/{id}   (calls userService.getUserBy_id)
    // 3. updateUser        -> PUT    /api/v1/users        (calls userService.updateUser)
    // 4. deleteUserById    -> DELETE /api/v1/users/{id}   (calls userService.deleteUserBy_Id)

}
