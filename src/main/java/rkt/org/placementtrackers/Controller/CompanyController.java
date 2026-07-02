package rkt.org.placementtrackers.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.placementtrackers.DTO.CompanyRequestDto;
import rkt.org.placementtrackers.DTO.CompanyResponseDto;
import rkt.org.placementtrackers.Service.CompanyService;

import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {
    @Autowired
    private CompanyService companyService;
    @PostMapping
    public ResponseEntity<CompanyResponseDto> createCompany(@RequestBody CompanyRequestDto companyRequestDto){
        return new ResponseEntity<>(companyService.createCompany(companyRequestDto), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponseDto> getCompanyById(@PathVariable Long id){
        return new ResponseEntity<>(companyService.getCompanyById(id),HttpStatus.OK);
    }
    @GetMapping()
    public ResponseEntity<List<CompanyResponseDto>> getAllCompanies(){
        return new ResponseEntity<>(companyService.getAllCompanies(),HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable Long id){
       companyService.deleteCompany(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponseDto> updateCompany(@RequestBody CompanyRequestDto companyRequestDto ,@PathVariable Long id ){
        return new ResponseEntity<>(companyService.updateCompany(companyRequestDto,id),HttpStatus.OK);
    }
}
