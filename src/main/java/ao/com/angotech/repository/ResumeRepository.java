package ao.com.angotech.repository;

import ao.com.angotech.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, String> {

    List<Resume> findByUserId(Long userId);
    List<Resume> findByAiModel(String aiModel);
    List<Resume> findByLanguage(String language);
    Optional<Resume> findTopByUserIdOrderByCreatedAtDesc(Long userId);
}
