package rkt.org.placementtrackers.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationNotFoundException.class)
    public ResponseEntity<?> applicationNotFoundException(ApplicationNotFoundException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date() ,
                HttpStatus.NOT_FOUND.value(),
                "Not Found",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(CompanyNotFoundException.class)
    public ResponseEntity<?> companyNotFoundException(CompanyNotFoundException ex ,WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date() ,
                HttpStatus.NOT_FOUND.value(),
                "Not Found",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(InterviewNotFoundException.class)
    public ResponseEntity<?> interviewNotFoundException(InterviewNotFoundException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date() ,
                HttpStatus.NOT_FOUND.value(),
                "Not Found",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(DuplicateApplicationException.class)
    public ResponseEntity<?> duplicateApplicationException(DuplicateApplicationException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(CandidateNotEligibleException.class)
    public ResponseEntity<?> candidateNotEligibleException(CandidateNotEligibleException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<?> userNotFoundException(UserNotFoundException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date() ,
                HttpStatus.NOT_FOUND.value(),
                "Not Found",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<?> userAlreadyExistsException(UserAlreadyExistsException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(CompanyAlreadyExistsException.class)
    public ResponseEntity<?> companyAlreadyExistsException(CompanyAlreadyExistsException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(InterviewAlreadyExistsException.class)
    public ResponseEntity<?> interviewAlreadyExistsException(InterviewAlreadyExistsException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(InvalidApplicationStatusException.class)
    public ResponseEntity<?> invalidApplicationStatusException(InvalidApplicationStatusException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(InvalidInterviewDateException.class)
    public ResponseEntity<?> invalidInterviewDateException(InvalidInterviewDateException ex , WebRequest webRequest){
        ErrorResponse response = new ErrorResponse(
                new Date(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                webRequest.getDescription(false),
                ex.getMessage()
        );
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
}
