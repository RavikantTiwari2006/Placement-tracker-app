package rkt.org.placementtrackers.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.placementtrackers.DTO.InterviewRequestDto;
import rkt.org.placementtrackers.DTO.InterviewResponseDto;
import rkt.org.placementtrackers.Entity.Company;
import rkt.org.placementtrackers.Entity.User;
import rkt.org.placementtrackers.Service.InterviewService;

import java.util.List;


@RestController
@RequestMapping("/api/interview")
public class InterviewController {
    @Autowired
    private InterviewService interviewService;
    @PostMapping
    public ResponseEntity<InterviewResponseDto> scheduleInterview(@RequestBody InterviewRequestDto interviewRequestDto ){
        return new ResponseEntity<>(interviewService.scheduleInterview(interviewRequestDto), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<InterviewResponseDto> getInterviewById(@PathVariable Long id){
        return new ResponseEntity<>(interviewService.getInterviewById(id),HttpStatus.OK);
    }
    @GetMapping()
    public ResponseEntity<List<InterviewResponseDto>> getAllInterviews(){
        return new ResponseEntity<>(interviewService.getAllInterviews(),HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public void deleteInterview(@PathVariable Long id){
        interviewService.deleteInterview(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<InterviewResponseDto> updateInterview(@RequestBody InterviewRequestDto interviewRequestDto , @PathVariable Long id ){
        return new ResponseEntity<>(interviewService.updateInterview(id,interviewRequestDto),HttpStatus.OK);
    }
    @PutMapping("/{id}/result")
    public ResponseEntity<InterviewResponseDto> updateInterviewResult(@PathVariable Long id, @RequestBody InterviewRequestDto interviewRequestDto ){
        return new ResponseEntity<>(interviewService.updateInterviewResult(id,interviewRequestDto),HttpStatus.OK);
    }
}
