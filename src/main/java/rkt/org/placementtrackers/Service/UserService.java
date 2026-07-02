package rkt.org.placementtrackers.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rkt.org.placementtrackers.DTO.UserRequestDto;
import rkt.org.placementtrackers.DTO.UserResponseDto;
import rkt.org.placementtrackers.Entity.User;
import rkt.org.placementtrackers.Exception.UserAlreadyExistsException;
import rkt.org.placementtrackers.Repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto registerUser(UserRequestDto userRequestDto){
        if(userRepository.findByUserName(userRequestDto.getUserName()).isPresent()){
            throw new UserAlreadyExistsException("User already registered");
        }
        User user = new User();
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        user.setRole(userRequestDto.getRole());
        user.setEmail(userRequestDto.getEmail());
        user.setUserName(userRequestDto.getUserName());
        user.setCgpa(userRequestDto.getCgpa());
        User saveUser = userRepository.save(user);
        return mapToDto(saveUser);
    }

    private UserResponseDto mapToDto(User user){
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setUserName(user.getUserName());
        userResponseDto.setId(user.getId());
        userResponseDto.setRole(user.getRole());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setCgpa(user.getCgpa());
        return userResponseDto;
    }
}
