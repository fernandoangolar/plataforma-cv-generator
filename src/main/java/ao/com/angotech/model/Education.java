package ao.com.angotech.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_education")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private Resume resume;
    private String institution;
    private String degree;
    private String fielOfStudy;
    private int startYear;
    private int endYear;
    private String description;

    public Education() {
    }

    public Education(Resume resume, String institution, String degree, String fielOfStudy, int startYear, int endYear, String description) {
        this.resume = resume;
        this.institution = institution;
        this.degree = degree;
        this.fielOfStudy = fielOfStudy;
        this.startYear = startYear;
        this.endYear = endYear;
        this.description = description;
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

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getFielOfStudy() {
        return fielOfStudy;
    }

    public void setFielOfStudy(String fielOfStudy) {
        this.fielOfStudy = fielOfStudy;
    }

    public int getStartYear() {
        return startYear;
    }

    public void setStartYear(int startYear) {
        this.startYear = startYear;
    }

    public int getEndYear() {
        return endYear;
    }

    public void setEndYear(int endYear) {
        this.endYear = endYear;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
