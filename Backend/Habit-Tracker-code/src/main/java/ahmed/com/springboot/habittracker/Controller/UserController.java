package ahmed.com.springboot.habittracker.Controller;

import ahmed.com.springboot.habittracker.Service.UserService;
import ahmed.com.springboot.habittracker.dto.request.UserCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.UserUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.UserDtoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    //todo _________________ Constructor_Injection __________________

    private final UserService userService ;


    //todo _________________ Endpoints_To_Implement __________________


    //todo ___________________ Get User ById _____________________
    @GetMapping("/{userId}")     // ToDO ---> url = /api/v1/users/{userId}
    public ResponseEntity<UserDtoResponse> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }



    //todo ___________________ update User _____________________
    @PutMapping("/{userId}")     // ToDO ---> url = /api/v1/users/{userId}
    public ResponseEntity<UserDtoResponse> updateUser( @PathVariable Long userId , @RequestBody @Valid UserUpdateRequestDto userUpdateRequestDto) {
        return ResponseEntity.ok(userService.updateUser(userUpdateRequestDto,userId));
    }




    //todo ___________________ deleteMyAccount _____________________
    @DeleteMapping("/{userId}")     // ToDO ---> url = /api/v1/users/{userId}
    public ResponseEntity<Void> deleteMyAccount(@PathVariable Long userId) {
              userService.deleteUserById(userId);
      return ResponseEntity.noContent().build();
    }


}
