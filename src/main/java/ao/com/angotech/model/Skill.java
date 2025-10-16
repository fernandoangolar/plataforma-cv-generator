package ao.com.angotech.model;

import ao.com.angotech.enums.Category;
import ao.com.angotech.enums.SkillLevel;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private Resume resume;
    private String name;
    private SkillLevel level;
    private Category categoryType;

    public Skill() {
    }

    public Skill(Resume resume, String name, SkillLevel level, Category categoryType) {
        this.resume = resume;
        this.name = name;
        this.level = level;
        this.categoryType = categoryType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Resume getResume() {
        return resume;
    }

    public void setResume(Resume resume) {
        this.resume = resume;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SkillLevel getLevel() {
        return level;
    }

    public void setLevel(SkillLevel level) {
        this.level = level;
    }

    public Category getCategoryType() {
        return categoryType;
    }

    public void setCategoryType(Category categoryType) {
        this.categoryType = categoryType;
    }
}
