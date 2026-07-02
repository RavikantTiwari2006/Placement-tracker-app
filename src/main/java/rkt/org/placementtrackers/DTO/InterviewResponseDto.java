package rkt.org.placementtrackers.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import rkt.org.placementtrackers.Entity.Application;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InterviewResponseDto {
    private Long id;
    private String roundType;
    private LocalDateTime interviewSchedule;
    private String status;
    private String result ;
}
