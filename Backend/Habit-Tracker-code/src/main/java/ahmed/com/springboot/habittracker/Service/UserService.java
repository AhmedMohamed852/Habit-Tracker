package ahmed.com.springboot.habittracker.Service;

import ahmed.com.springboot.habittracker.dto.request.UserCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.UserUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.UserDtoResponse;
import ahmed.com.springboot.habittracker.model.entity.User;

public interface UserService {

    UserDtoResponse createUser(UserCreateRequestDto userDtoRequest);

    UserDtoResponse updateUser(UserUpdateRequestDto userDtoRequest  ,  Long user_id);


    void deleteUserById(Long  id);


    UserDtoResponse getUserById(Long id);

    UserDtoResponse getUserByUserName(String username);


    User getUserReferenceById(Long id);


}
