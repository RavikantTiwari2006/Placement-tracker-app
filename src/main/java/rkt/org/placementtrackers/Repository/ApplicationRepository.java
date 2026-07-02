package rkt.org.placementtrackers.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.placementtrackers.Entity.Application;
import rkt.org.placementtrackers.Entity.Company;
import rkt.org.placementtrackers.Entity.User;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application,Long> {
    Boolean existsByUserAndCompany(User user , Company company);

    List<Application> findApplicationByUserId(Long user_id);
}
