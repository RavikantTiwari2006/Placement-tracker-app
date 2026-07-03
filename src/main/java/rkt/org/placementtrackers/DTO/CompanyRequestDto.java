package rkt.org.placementtrackers.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyRequestDto {

    private String name;
    private String location;
    private String eligibilityCriteria;
    private String packageOffered;
    private String jobRole;
}
