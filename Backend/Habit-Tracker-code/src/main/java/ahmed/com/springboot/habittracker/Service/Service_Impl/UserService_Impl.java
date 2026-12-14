package ahmed.com.springboot.habittracker.Service.Service_Impl;

import ahmed.com.springboot.habittracker.CustomExceptions.EmailAlreadyExistsException;
import ahmed.com.springboot.habittracker.CustomExceptions.UserNameAlreadyExistsException;
import ahmed.com.springboot.habittracker.CustomExceptions.UserNotFoundException;
import ahmed.com.springboot.habittracker.Service.UserService;
import ahmed.com.springboot.habittracker.dto.request.UserCreateRequestDto;
import ahmed.com.springboot.habittracker.dto.request.UserUpdateRequestDto;
import ahmed.com.springboot.habittracker.dto.response.UserDtoResponse;
import ahmed.com.springboot.habittracker.mapper.UserMapper;
import ahmed.com.springboot.habittracker.model.entity.User;
import ahmed.com.springboot.habittracker.repository.User_Repo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService_Impl implements UserService {




    //todo _________________ Constructor_Injection  __________________

    private final User_Repo userRepo;
    private final UserMapper userMapper;




    //todo ___________________ Creat_New_User  ________________________
    @Transactional
    @Override
    public UserDtoResponse creatUser(UserCreateRequestDto userDtoRequest) {

        validateUserUniqueness(userDtoRequest);

        User user = userMapper.toEntity(userDtoRequest);
        user.setPassword(userDtoRequest.getPassword());

       User userResponse = userRepo.save(user);
       return userMapper.toDto(userResponse);

    }


    //todo __________________ Update_User _____________________
    @Override
    @Transactional
    public UserDtoResponse updateUser(UserUpdateRequestDto userDtoRequest,  Long user_id) {
        User currentUser = userRepo.findById(user_id).orElseThrow(UserNotFoundException::new);

        validateUpdateUniqueness(userDtoRequest, currentUser);

        userMapper.updateEntity(userDtoRequest, currentUser);
        return userMapper.toDto(currentUser);

    }


    //todo ______________ Delete_UserBy_Id _____________________
    @Override
    @Transactional
    public void deleteUserBy_Id(Long id) {
        userRepo.delete(userRepo.findById(id).orElseThrow(UserNotFoundException::new));
    }


    //todo ________________ Get_UserBy_Id __________________
    @Override
    @Transactional(readOnly = true)
    public UserDtoResponse getUserBy_id(Long id) {

        User user = userRepo.findById(id).orElseThrow(UserNotFoundException::new);
        return userMapper.toDto(user);
    }

    //todo ________________ Get_UserByUserName __________________
    @Override
    public UserDtoResponse getUserByUserName(String username) {
        User user = userRepo.findByUserName(username).orElseThrow(UserNotFoundException::new);
        return userMapper.toDto(user);
    }

    //todo ________________ Get_UserProxy_ById __________________
    @Override
    @Transactional(readOnly = true)
    public User getUserReferenceById(Long id) {
      return  userRepo.getReferenceById(id);
    }


    //todo ____________________________________________________
    //todo _________________ Validation _______________________
    //todo ____________________________________________________

    private void validateUserUniqueness(UserCreateRequestDto request) {

        if (userRepo.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException();
        }

        if (userRepo.existsByUserName(request.getUserName())) {
            throw new UserNameAlreadyExistsException();
        }
    }


    private void validateUpdateUniqueness(
            UserUpdateRequestDto request, User currentUser) {

        if (request.getUserName() != null &&
                userRepo.existsByUserNameAndIdNot(
                        request.getUserName(), currentUser.getId())) {

            throw new UserNameAlreadyExistsException();
        }
    }




}
