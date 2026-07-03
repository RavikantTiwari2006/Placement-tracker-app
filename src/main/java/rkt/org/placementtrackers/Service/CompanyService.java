package rkt.org.placementtrackers.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rkt.org.placementtrackers.DTO.CompanyRequestDto;
import rkt.org.placementtrackers.DTO.CompanyResponseDto;
import rkt.org.placementtrackers.Entity.Company;
import rkt.org.placementtrackers.Exception.CompanyAlreadyExistsException;
import rkt.org.placementtrackers.Exception.CompanyNotFoundException;
import rkt.org.placementtrackers.Repository.CompanyRepository;
import java.util.*;

@Service
public class CompanyService {
    @Autowired
    private CompanyRepository companyRepository;

    public CompanyResponseDto createCompany(CompanyRequestDto companyRequestDto){
        if(companyRepository.findByName(companyRequestDto.getName()).isPresent()){
            throw new CompanyAlreadyExistsException("Company already exists");
        }
        Company company = new Company();
        company.setName(companyRequestDto.getName());
        company.setLocation(companyRequestDto.getLocation());
        company.setPackageOffered(companyRequestDto.getPackageOffered());
        company.setEligibilityCriteria(companyRequestDto.getEligibilityCriteria());
        company.setJobRole(companyRequestDto.getJobRole());
        Company saveCompany = companyRepository.save(company);
        return mapToDto(saveCompany);
    }
    public CompanyResponseDto getCompanyById(Long id){
        Company company = companyRepository.findById(id)
                .orElseThrow(()-> new CompanyNotFoundException("Company not found"));
        return mapToDto(company);
    }
    public List<CompanyResponseDto> getAllCompanies(){

        List<Company> companies = companyRepository.findAll();

        return companies.stream()
                .map(this::mapToDto)
                .toList();
    }
    public CompanyResponseDto updateCompany(CompanyRequestDto companyRequestDto, Long id){
        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new CompanyNotFoundException(
                                "Company not found"));
        company.setName(companyRequestDto.getName());
        company.setLocation(companyRequestDto.getLocation());
        company.setPackageOffered(companyRequestDto.getPackageOffered());
        company.setEligibilityCriteria(companyRequestDto.getEligibilityCriteria());
        Company saveCompany = companyRepository.save(company);
        return mapToDto(saveCompany);
    }
    public void deleteCompany(Long id){
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new CompanyNotFoundException("Company not found"));
        companyRepository.delete(company);
    }
   private CompanyResponseDto mapToDto(Company company){
        CompanyResponseDto companyResponseDto = new CompanyResponseDto();
        companyResponseDto.setName(company.getName());
        companyResponseDto.setLocation(company.getLocation());
        companyResponseDto.setEligibilityCriteria(company.getEligibilityCriteria());
        companyResponseDto.setPackageOffered(company.getPackageOffered());
        companyResponseDto.setId(company.getId());
        return companyResponseDto;
   }
}
