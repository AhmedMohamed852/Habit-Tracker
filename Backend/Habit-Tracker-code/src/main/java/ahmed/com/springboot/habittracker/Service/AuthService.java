package ahmed.com.springboot.habittracker.Service;

import ahmed.com.springboot.habittracker.dto.request.LoginRequestDto;
import ahmed.com.springboot.habittracker.dto.request.UserCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.UserDtoResponse;

public interface AuthService {

    UserDtoResponse login (LoginRequestDto  loginRequestDto);

    UserDtoResponse register (UserCreateRequestDto userCreateRequestDto);

}
