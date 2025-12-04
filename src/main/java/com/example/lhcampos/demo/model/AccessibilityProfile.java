package com.example.lhcampos.demo.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class AccessibilityProfile {
    // Configurações cruciais para sistemas inclusivos
    private boolean highContrastMode;
    private String fontScale; // ex: "1.0", "1.5", "2.0"
    private boolean screenReaderOptimized; // Simplifica a DOM para leitores
    private boolean dyslexiaFriendlyFont; // Troca a fonte padrão
}
