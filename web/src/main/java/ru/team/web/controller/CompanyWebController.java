package ru.team.web.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.team.core.dto.CompanyCreateDto;
import ru.team.core.dto.CompanyDto;
import ru.team.web.feign.CompanyCoreServiceClient;

@Validated
@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "library-users")
public class CompanyWebController {
    private final CompanyCoreServiceClient companyCoreServiceClient;

    @PostMapping("/companies")
    public ResponseEntity<CompanyDto> addCompany(@RequestBody CompanyCreateDto companyCreateDto) {
        CompanyDto createdCompany = companyCoreServiceClient.addCompany(companyCreateDto);
        return ResponseEntity.ok(createdCompany);
    }

    @DeleteMapping("/companies/{id}")
    public void deleteCompany(@PathVariable Long id) {
        companyCoreServiceClient.deleteCompany(id);
    }
}