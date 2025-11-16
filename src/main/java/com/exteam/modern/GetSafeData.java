package com.exteam.modern;

import org.jspecify.annotations.Nullable;

/**
 * ☣️ C'est notre vieille classe "problématique".
 * * En la marquant @NullUnmarked, on dit au checker :
 * 1. Ne pas vérifier le code à l'intérieur de cette classe.
 * 2. Dire à tous ceux qui APPELLENT cette classe que ses
 * méthodes retournent des valeurs "douteuses" (non-garanties).
 */
public class GetSafeData {

    /**
     * Cette méthode ne respecte PAS la règle @NonNull du package.
     * Grâce à @NullUnmarked sur la classe, le compilateur
     * ne génère PAS d'erreur ici.
     */
    public @Nullable Integer getSafeData(String id) {
        int size = id.length();
        if(size < 6) return null;
        return 9;
    }
}