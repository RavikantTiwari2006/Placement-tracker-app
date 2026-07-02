package rkt.org.placementtrackers.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_GATEWAY)
public class InvalidInterviewDateException extends RuntimeException {
    public InvalidInterviewDateException(String message) {
        super(message);
    }
}
