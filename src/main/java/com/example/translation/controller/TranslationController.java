package com.example.translation.controller;

import com.example.translation.entity.Translation;
import com.example.translation.service.TranslationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/translations")
@CrossOrigin(origins = "*")
public class TranslationController {
    
    @Autowired
    private TranslationService translationService;
    
    @PostMapping
    public ResponseEntity<Translation> addTranslation(@RequestBody TranslationRequest request) {
        try {
            Translation translation = translationService.saveTranslation(request.getChineseText());
            return ResponseEntity.ok(translation);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Translation>> getAllTranslations() {
        try {
            List<Translation> translations = translationService.getAllTranslations();
            return ResponseEntity.ok(translations);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // 内部类用于接收请求数据
    public static class TranslationRequest {
        private String chineseText;
        
        public String getChineseText() {
            return chineseText;
        }
        
        public void setChineseText(String chineseText) {
            this.chineseText = chineseText;
        }
    }
}
