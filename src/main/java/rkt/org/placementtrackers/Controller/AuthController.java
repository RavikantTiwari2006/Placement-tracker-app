package rkt.org.placementtrackers.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rkt.org.placementtrackers.DTO.UserRequestDto;
import rkt.org.placementtrackers.DTO.UserResponseDto;
import rkt.org.placementtrackers.Service.UserService;

@RestController
@RequestMapping("/api/register")
public class AuthController {
    @Autowired
    private UserService userService;
    @PostMapping
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody UserRequestDto userRequestDto){
        return new ResponseEntity<>(userService.registerUser(userRequestDto), HttpStatus.CREATED);
    }
}
