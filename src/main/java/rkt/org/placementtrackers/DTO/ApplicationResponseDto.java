package rkt.org.placementtrackers.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponseDto {

    private Long id;
    private String applicationNumber;
    private LocalDate applicationDate;
    private String status;
    private String companyName;


}
