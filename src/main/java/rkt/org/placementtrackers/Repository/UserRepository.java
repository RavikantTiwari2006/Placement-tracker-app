package rkt.org.placementtrackers.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.placementtrackers.Entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUserName(String userName);
}
