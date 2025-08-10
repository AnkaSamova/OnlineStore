package ru.team.core.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.team.core.dto.CompanyCreateDto;
import ru.team.core.dto.CompanyDto;
import ru.team.core.entity.Company;
import ru.team.core.repository.CompanyRepository;
import ru.team.core.service.CompanyCoreService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyCoreServiceImpl implements CompanyCoreService {
    private final CompanyRepository companyRepository;

    @Override
    public List<CompanyDto> getAllCompanies() {
        log.info("Try to get all companies");
        List<Company> allCompanies = companyRepository.findAll();
        log.info("Found {} companies", allCompanies.size());
        return allCompanies.stream().map(this::convertEntityToDto).collect(Collectors.toList());
    }

    @Override
    public CompanyDto addCompany(CompanyCreateDto companyCreateDto) {
        log.info("Try to create company using input data: {}", companyCreateDto.toString());
        Company company = companyRepository.save(convertDtoToEntity(companyCreateDto));
        CompanyDto companyDto = convertEntityToDto(company);
        log.info("New company created: {}", companyDto.toString());
        return companyDto;
    }

    @Override
    public void deleteCompany(Long id) {
        log.info("Try to delete company with id {}", id);
        Optional<Company> company = companyRepository.findById(id);
        if (company.isPresent()) {
            companyRepository.deleteById(id);
            log.info("Company with id {} deleted", id);
        } else {
            log.error("Company with id {} not found", id);
            throw new NoSuchElementException("No value present");
        }
    }

    private CompanyDto convertEntityToDto(Company company) { //stream не используем,тк в полях класса Company нет коллекции
        return CompanyDto.builder()
                .id(company.getId())
                .name_company(company.getName_company())
                .build();
    }

    private Company convertDtoToEntity(CompanyCreateDto companyCreateDto) {
        return Company.builder()
                .name_company(companyCreateDto.getName_company())
                .build();
    }
}