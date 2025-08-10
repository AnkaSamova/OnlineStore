package ru.team.core.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.team.core.dto.CompanyCreateDto;
import ru.team.core.dto.CompanyDto;
import ru.team.core.service.CompanyCoreService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CompanyCoreController {
    private final CompanyCoreService companyCoreService;

    @GetMapping("/v1/companies")
    public ResponseEntity<List<CompanyDto>> getAllCompanies() {
        List<CompanyDto> companies = companyCoreService.getAllCompanies();
        return ResponseEntity.ok(companies);
    }

    @PostMapping("/v1/companies")
    public ResponseEntity<Map<String, Object>> addCompany(@RequestBody @Valid CompanyCreateDto companyCreateDto) {
        CompanyDto companyDto = companyCoreService.addCompany(companyCreateDto);
        Map<String, Object> response = new HashMap<>();
        response.put("id", companyDto.getId());
        response.put("name_company", companyDto.getName_company());
        response.put("message", "Company added successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @DeleteMapping("/v1/companies/{id}")
    public ResponseEntity<Map<String, String>> deleteCompany(@PathVariable("id") Long id) {
        companyCoreService.deleteCompany(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Company deleted successfully");
        return ResponseEntity.ok(response);
    }
}