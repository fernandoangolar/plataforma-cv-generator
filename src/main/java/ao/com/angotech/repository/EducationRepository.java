package ao.com.angotech.repository;

import ao.com.angotech.model.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EducationRepository extends JpaRepository<Education, String> {

    List<Education> findByResumeId(Long resumeId);
}
