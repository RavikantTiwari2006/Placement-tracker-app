package rkt.org.placementtrackers.Service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import rkt.org.placementtrackers.DTO.ApplicationRequestDto;
import rkt.org.placementtrackers.DTO.ApplicationResponseDto;
import rkt.org.placementtrackers.Entity.Application;
import rkt.org.placementtrackers.Entity.Company;
import rkt.org.placementtrackers.Entity.User;
import rkt.org.placementtrackers.Exception.*;
import rkt.org.placementtrackers.Repository.ApplicationRepository;
import rkt.org.placementtrackers.Repository.CompanyRepository;
import rkt.org.placementtrackers.Repository.UserRepository;

import java.time.LocalDate;

import java.util.List;
import java.util.UUID;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository ;
    private final CompanyRepository companyRepository;

    public ApplicationService(ApplicationRepository applicationRepository, UserRepository userRepository, CompanyRepository companyRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
    }
        @Transactional
        public ApplicationResponseDto applyToCompany (ApplicationRequestDto applicationRequestDto)
        {
            User user = userRepository.findById(applicationRequestDto.getUserId())
                    .orElseThrow(() -> new UserNotFoundException("User not found"));
            Company company = companyRepository.findById(applicationRequestDto.getCompanyId())
                    .orElseThrow(() -> new CompanyNotFoundException("Company not found"));
            if (applicationRepository.existsByUserAndCompany(user, company)) {
                throw new DuplicateApplicationException("Already Applied");}
            double studentCgpa =
                    Double.parseDouble(user.getCgpa());
            double requiredCgpa =
                    Double.parseDouble(
                            company.getEligibilityCriteria());
            if(studentCgpa < requiredCgpa ){
                throw new CandidateNotEligibleException("Candidate not eligible ");
            }
                Application application = new Application();
                application.setUser(user);
                application.setCompany(company);
                application.setStatus("APPLIED");
                application.setApplicationNumber(UUID.randomUUID().toString());
                application.setApplicationDate(LocalDate.now());
                Application saveApplication = applicationRepository.save(application);
            return mapToDto(saveApplication);
            }

            public ApplicationResponseDto getApplicationById(Long id){
                Application application = applicationRepository.findById(id)
                        .orElseThrow(()->new ApplicationNotFoundException("Application not found"));
                return mapToDto(application);
            }
            public List<ApplicationResponseDto> getApplicationByUser(Long id){
                List<Application> application = applicationRepository.findApplicationByUserId(id);
                return application.stream()
                        .map(this::mapToDto)
                        .toList();
            }
        private ApplicationResponseDto mapToDto (Application application){
            ApplicationResponseDto applicationResponseDto = new ApplicationResponseDto();
            applicationResponseDto.setId(application.getId());
            applicationResponseDto.setApplicationNumber(application.getApplicationNumber());
            applicationResponseDto.setCompanyName(application.getCompany().getName());
            applicationResponseDto.setApplicationDate(application.getApplicationDate());
            applicationResponseDto.setStatus(application.getStatus());

            return applicationResponseDto;
        }
    }
