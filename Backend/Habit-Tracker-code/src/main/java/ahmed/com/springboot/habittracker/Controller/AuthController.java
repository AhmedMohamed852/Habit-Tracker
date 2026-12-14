package ahmed.com.springboot.habittracker.Controller;


import ahmed.com.springboot.habittracker.Service.AuthService;
import ahmed.com.springboot.habittracker.dto.request.LoginRequestDto;
import ahmed.com.springboot.habittracker.dto.request.UserCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.UserDtoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    //todo _________________ Constructor_Injection  __________________

    private final AuthService authService;




    //todo ___________________ create New User _____________________
    @PostMapping("/register")
    public ResponseEntity<UserDtoResponse> register(@RequestBody @Valid UserCreateRequestDto userCreateRequestDto) {

        UserDtoResponse userDtoResponse = authService.register(userCreateRequestDto);
        URI uri = URI.create("/api/v1/users/" + userDtoResponse.getId());
        return ResponseEntity.created(uri).body(userDtoResponse);
    }


    //todo ___________________ Login To My Account _____________________
    @PostMapping("/login")
    public ResponseEntity<UserDtoResponse> login(@RequestBody @Valid LoginRequestDto loginRequestDto){

       return ResponseEntity.ok(authService.login(loginRequestDto));
    }



}
