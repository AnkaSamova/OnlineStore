package ru.team.core.service;

import ru.team.core.dto.CompanyCreateDto;
import ru.team.core.dto.CompanyDto;

import java.util.List;

public interface CompanyCoreService {
    CompanyDto addCompany(CompanyCreateDto companyCreateDto);

    List<CompanyDto> getAllCompanies();

    void deleteCompany(Long id);
}