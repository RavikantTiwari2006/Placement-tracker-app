package rkt.org.placementtrackers.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.placementtrackers.Entity.Company;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company,Long> {
    Optional<Company> findByName(String name);
}
