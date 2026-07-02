package rkt.org.placementtrackers.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.placementtrackers.DTO.ApplicationRequestDto;
import rkt.org.placementtrackers.DTO.ApplicationResponseDto;
import rkt.org.placementtrackers.Service.ApplicationService;

import java.util.List;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {
    @Autowired
    private ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<ApplicationResponseDto> applyToCompany(@RequestBody ApplicationRequestDto applicationRequestDto) {
        return new ResponseEntity<>(applicationService.applyToCompany(applicationRequestDto), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApplicationResponseDto> getApplicationById(@PathVariable Long id){
        return new ResponseEntity<>(applicationService.getApplicationById(id),HttpStatus.OK);
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<List<ApplicationResponseDto>>getApplicationByUser(@PathVariable Long id){
        return new ResponseEntity<>(applicationService.getApplicationByUser(id),HttpStatus.OK);
    }
}
