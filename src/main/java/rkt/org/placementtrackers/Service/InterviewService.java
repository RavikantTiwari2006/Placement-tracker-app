package rkt.org.placementtrackers.Service;

import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.emitter.Emitable;
import rkt.org.placementtrackers.DTO.InterviewRequestDto;
import rkt.org.placementtrackers.DTO.InterviewResponseDto;
import rkt.org.placementtrackers.Entity.Application;
import rkt.org.placementtrackers.Entity.Company;
import rkt.org.placementtrackers.Entity.Interview;
import rkt.org.placementtrackers.Entity.User;
import rkt.org.placementtrackers.Exception.*;
import rkt.org.placementtrackers.Repository.ApplicationRepository;
import rkt.org.placementtrackers.Repository.InterviewRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;
    private final EmailService emailService;

    public InterviewService(InterviewRepository interviewRepository, ApplicationRepository applicationRepository, EmailService emailService) {
        this.interviewRepository = interviewRepository;
        this.applicationRepository = applicationRepository;
        this.emailService = emailService;
    }

    public InterviewResponseDto scheduleInterview(InterviewRequestDto interviewRequestDto ){
        Application application = applicationRepository.findById(interviewRequestDto.getApplicationId())
                .orElseThrow(()->new ApplicationNotFoundException("Application not found"));

        if (!application.getStatus().equals("SHORTLISTED")) {
            throw new InvalidApplicationStatusException("Only shortlisted applications can be scheduled ");
        }
        if(interviewRepository.existsApplicationById(interviewRequestDto.getApplicationId())){
            throw new InterviewAlreadyExistsException("Interview already exists");
        }

        if(!interviewRequestDto.getInterviewSchedule().isAfter(LocalDateTime.now())){
            throw new InvalidInterviewDateException("Invalid date ");
        }
        Interview interview = new Interview();
        interview.setApplication(application);
        interview.setInterviewSchedule(interviewRequestDto.getInterviewSchedule());
        interview.setRoundType(interviewRequestDto.getRoundType());
        Interview saveInterview = interviewRepository.save(interview);

        application.setStatus("INTERVIEW_SCHEDULED");
        applicationRepository.save(application);
        return mapToDto(saveInterview);

    }

    public InterviewResponseDto getInterviewById(Long id){
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(()->new InterviewNotFoundException("Interview not found"));
        return mapToDto(interview);
    }
    public List<InterviewResponseDto> getAllInterviews(){
        List<Interview> interviews = interviewRepository.findAll();
        return interviews.stream()
                .map(this::mapToDto)
                .toList();
    }

    public InterviewResponseDto updateInterview(Long id,InterviewRequestDto interviewRequestDto){
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(()->new InterviewNotFoundException("Interview not found"));

        interview.setInterviewSchedule(interviewRequestDto.getInterviewSchedule());
        interview.setRoundType(interviewRequestDto.getRoundType());
        Interview saveInterview = interviewRepository.save(interview);

        return mapToDto(saveInterview);
    }
    public void deleteInterview(Long id){
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(()->new InterviewNotFoundException("Interview not found"));
        interviewRepository.delete(interview);
    }
    public InterviewResponseDto updateInterviewResult(Long id, InterviewRequestDto interviewRequestDto ){
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(()->new InterviewNotFoundException("Interview not found"));
        interview.setResult(interviewRequestDto.getResult());
        Application application = interview.getApplication();
        User user = application.getUser();
        Company company = application.getCompany();
        if ("SELECTED".equals(interviewRequestDto.getResult())) {
            application.setStatus("SELECTED");
        emailService.sendSelectedEmail(user.getEmail(), user.getUserName(), company.getName() , company.getJobRole());
        } else if ("REJECTED".equals(interviewRequestDto.getResult())) {
            application.setStatus("REJECTED");
            emailService.sendRejectedEmail(user.getEmail(), user.getUserName(), company.getName());
        } else {
            throw new RuntimeException("Invalid interview result");
        }
        interviewRepository.save(interview);
        applicationRepository.save(application);

        return mapToDto(interview);
    }
    private InterviewResponseDto mapToDto(Interview interview){
        InterviewResponseDto interviewResponseDto = new InterviewResponseDto();
        interviewResponseDto.setInterviewSchedule(interview.getInterviewSchedule());
        interviewResponseDto.setId(interview.getId());
        interviewResponseDto.setRoundType(interview.getRoundType());
        interviewResponseDto.setResult(interview.getResult());
        return interviewResponseDto;
    }

}
