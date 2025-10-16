package ao.com.angotech.repository;

import ao.com.angotech.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, String> {

    List<Skill> findByResumeId(Long resumeId);
    List<Skill> findByNameContainingIgnoreCase(String name);
}
