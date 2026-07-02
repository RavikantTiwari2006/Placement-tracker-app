package rkt.org.placementtrackers.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InterviewRequestDto {
    private LocalDateTime interviewSchedule;
    private String roundType;
    private Long applicationId;
    private String result;
}
