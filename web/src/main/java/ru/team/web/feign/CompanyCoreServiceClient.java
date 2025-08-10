package ru.team.web.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import ru.team.core.dto.CompanyCreateDto;
import ru.team.core.dto.CompanyDto;

@FeignClient(
        name = "CompanyCore",
        url = "http://localhost:8080"
)
public interface CompanyCoreServiceClient {
    @PostMapping("/api/v1/companies")
    CompanyDto addCompany(@RequestBody /*@Valid*/ CompanyCreateDto companyCreateDto);

    @DeleteMapping("/api/v1/companies/{id}")
    void deleteCompany(@PathVariable("id") Long id);
}