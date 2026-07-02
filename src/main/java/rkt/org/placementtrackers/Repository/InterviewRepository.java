package rkt.org.placementtrackers.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.placementtrackers.Entity.Interview;

public interface InterviewRepository extends JpaRepository<Interview,Long> {
    boolean existsApplicationById(Long id);
}
