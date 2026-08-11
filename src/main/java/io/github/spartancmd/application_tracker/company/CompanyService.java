package io.github.spartancmd.application_tracker.company;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public Company createCompany(CompanyRequest request) {
        return companyRepository.save(new Company(
                request.name(),
                request.street(),
                request.houseNumber(),
                request.postalCode(),
                request.city(),
                request.phoneNumber(),
                request.website()));
    }

    public List<Company> getCompanies() {
        return companyRepository.findAll();
    }

    public Optional<Company> getCompany(UUID id) {
        return companyRepository.findById(id);
    }

    public Optional<Company> updateCompany(UUID id, CompanyRequest request) {
        Optional<Company> company = companyRepository.findById(id);
        Company updatedCompany;

        if (company.isEmpty()) {
            return company;
        }

        updatedCompany = company.get();

        updatedCompany.setName(request.name());
        updatedCompany.setStreet(request.street());
        updatedCompany.setHouseNumber(request.houseNumber());
        updatedCompany.setPostalCode(request.postalCode());
        updatedCompany.setCity(request.city());
        updatedCompany.setPhoneNumber(request.phoneNumber());
        updatedCompany.setWebsite(request.website());

        companyRepository.save(updatedCompany);

        return company;
    }

    public boolean deleteCompany(UUID id) {
        if (companyRepository.findById(id).isEmpty()) {
            return false;
        }

        companyRepository.deleteById(id);

        return true;
    }
}
