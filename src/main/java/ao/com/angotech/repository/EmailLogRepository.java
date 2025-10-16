package ao.com.angotech.repository;

import ao.com.angotech.model.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EmailLogRepository extends JpaRepository<EmailLog, String> {

    List<EmailLog> findByUserId(Long userId);
    List<EmailLog> findByStatus(String status);
    List<EmailLog> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}
