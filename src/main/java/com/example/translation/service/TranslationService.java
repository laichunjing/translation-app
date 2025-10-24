package com.example.translation.service;

import com.example.translation.entity.Translation;
import com.example.translation.repository.TranslationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TranslationService {
    
    @Autowired
    private TranslationRepository translationRepository;
    
    public Translation saveTranslation(String chineseText) {
        // 这里可以集成真实的翻译API，现在先模拟翻译结果
        String translatedText = translateText(chineseText);
        Translation translation = new Translation(chineseText, translatedText);
        return translationRepository.save(translation);
    }
    
    public List<Translation> getAllTranslations() {
        return translationRepository.findAllByOrderByCreatedAtDesc();
    }
    
    private String translateText(String chineseText) {
        // 模拟翻译逻辑，实际项目中可以调用翻译API
        // 这里简单地将中文转换为拼音作为示例
        return "Translation of: " + chineseText;
    }
}
