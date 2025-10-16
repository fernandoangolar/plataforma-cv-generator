package ao.com.angotech.repository;

import ao.com.angotech.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperienceRepository extends JpaRepository<Experience, String> {

    List<Experience> findByResumeId(Long resumeId);
}
