package rkt.org.placementtrackers.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {

    private String userName;
    private String email;
    private String password;
    private String role;
    private String cgpa;
}
