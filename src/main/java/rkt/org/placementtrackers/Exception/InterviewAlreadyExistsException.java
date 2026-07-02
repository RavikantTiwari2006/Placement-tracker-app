package rkt.org.placementtrackers.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InterviewAlreadyExistsException extends RuntimeException{
    public InterviewAlreadyExistsException(String message) {
        super(message);
    }
}
