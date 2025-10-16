package ao.com.angotech.model;

import ao.com.angotech.enums.AIModelType;
import ao.com.angotech.enums.ResumeFormat;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_resumes")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private User user;

    private AIModelType aiModel;

    private String title;
    private String content;
    private ResumeFormat format;
    private String language;
    private int version;
    private boolean sentByEmail;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Resume() {
    }

    public Resume(User user, AIModelType aiModel, String title, String content, ResumeFormat format, String language, int version, boolean sentByEmail) {
        this.user = user;
        this.aiModel = aiModel;
        this.title = title;
        this.content = content;
        this.format = format;
        this.language = language;
        this.version = version;
        this.sentByEmail = sentByEmail;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public AIModelType getAiModel() {
        return aiModel;
    }

    public void setAiModel(AIModelType aiModel) {
        this.aiModel = aiModel;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public ResumeFormat getFormat() {
        return format;
    }

    public void setFormat(ResumeFormat format) {
        this.format = format;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isSentByEmail() {
        return sentByEmail;
    }

    public void setSentByEmail(boolean sentByEmail) {
        this.sentByEmail = sentByEmail;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
