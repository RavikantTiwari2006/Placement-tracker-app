package rkt.org.placementtrackers.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.placementtrackers.Entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
}
