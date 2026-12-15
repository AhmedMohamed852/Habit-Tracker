package ahmed.com.springboot.habittracker.Service.Service_Impl;

import ahmed.com.springboot.habittracker.CustomExceptions.InvalidUserNameOrPasswordException;
import ahmed.com.springboot.habittracker.Service.AuthService;
import ahmed.com.springboot.habittracker.Service.UserService;
import ahmed.com.springboot.habittracker.dto.request.LoginRequestDto;
import ahmed.com.springboot.habittracker.dto.request.UserCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.UserDtoResponse;
import ahmed.com.springboot.habittracker.mapper.UserMapper;
import ahmed.com.springboot.habittracker.model.entity.User;
import ahmed.com.springboot.habittracker.repository.User_Repo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {


    //todo _________________ Constructor_Injection  __________________

    private final UserService userService;
    private final User_Repo userRepo;
    private final UserMapper userMapper;






    //todo ___________________ Login _____________________
    @Override
    public UserDtoResponse login(LoginRequestDto loginRequestDto) {

       User user = userRepo.
                findByUserName(loginRequestDto.getUserName()).orElseThrow(InvalidUserNameOrPasswordException::new);

        if (!loginRequestDto.getPassword().equals(user.getPassword())) {
            throw new InvalidUserNameOrPasswordException();
        }

        return userMapper.toDto(user);
    }



    //todo ___________________ Crete New User _____________________
    @Override
    public UserDtoResponse register(UserCreateRequestDto userCreateRequestDto) {
       return userService.createUser(userCreateRequestDto);
    }
}
