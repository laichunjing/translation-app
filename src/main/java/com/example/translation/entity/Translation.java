package com.example.translation.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "translations")
public class Translation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String chineseText;
    
    @Column(nullable = false)
    private String translatedText;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // 构造函数
    public Translation() {}
    
    public Translation(String chineseText, String translatedText) {
        this.chineseText = chineseText;
        this.translatedText = translatedText;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getter和Setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getChineseText() {
        return chineseText;
    }
    
    public void setChineseText(String chineseText) {
        this.chineseText = chineseText;
    }
    
    public String getTranslatedText() {
        return translatedText;
    }
    
    public void setTranslatedText(String translatedText) {
        this.translatedText = translatedText;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
