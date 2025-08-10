package ru.team.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.team.core.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}