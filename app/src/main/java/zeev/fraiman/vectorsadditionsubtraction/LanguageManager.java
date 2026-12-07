package zeev.fraiman.vectorsadditionsubtraction;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import java.util.Locale;

public final class LanguageManager {

    public static final String LANG_ENGLISH = "en";
    public static final String LANG_RUSSIAN = "ru";
    public static final String LANG_UKRAINIAN = "uk";
    public static final String LANG_POLISH = "pl";
    public static final String LANG_CZECH = "cs";
    public static final String LANG_HEBREW = "he";

    public static final String DEFAULT_LANGUAGE = LANG_ENGLISH;

    private static final String PREFS_NAME = "app_language_prefs";
    private static final String KEY_LANGUAGE = "selected_language";

    private LanguageManager() {
    }

    @NonNull
    public static String getSavedLanguage(@NonNull Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String saved = prefs.getString(KEY_LANGUAGE, DEFAULT_LANGUAGE);
        return normalizeLanguageCode(saved);
    }

    public static void saveLanguage(@NonNull Context context, @NonNull String languageCode) {
        String normalized = normalizeLanguageCode(languageCode);
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_LANGUAGE, normalized).apply();
    }

    /**
     * Saves the language and applies it via AppCompatDelegate if it differs from the current
     * application locale.
     */
    public static void setAndApplyLanguage(@NonNull Context context, @NonNull String languageCode) {
        String normalized = normalizeLanguageCode(languageCode);
        saveLanguage(context, normalized);
        applyLocaleIfNeeded(normalized);
    }

    /**
     * Ensures the saved language (defaulting to English) is currently applied.
     */
    public static void applySavedLanguage(@NonNull Context context) {
        String saved = getSavedLanguage(context);
        applyLocaleIfNeeded(saved);
    }

    private static void applyLocaleIfNeeded(@NonNull String targetLanguage) {
        LocaleListCompat currentLocales = AppCompatDelegate.getApplicationLocales();
        if (!currentLocales.isEmpty()) {
            Locale current = currentLocales.get(0);
            if (current != null && targetLanguage.equals(normalizeLanguageCode(current.getLanguage()))) {
                return;
            }
        }
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(targetLanguage));
    }

    @NonNull
    public static String normalizeLanguageCode(@Nullable String code) {
        if (code == null || code.trim().isEmpty()) {
            return DEFAULT_LANGUAGE;
        }
        String trimmed = code.trim().toLowerCase(Locale.ROOT);
        int dashIndex = trimmed.indexOf('-');
        String baseLang = dashIndex > 0 ? trimmed.substring(0, dashIndex) : trimmed;
        switch (baseLang) {
            case LANG_ENGLISH:
                return LANG_ENGLISH;
            case LANG_RUSSIAN:
                return LANG_RUSSIAN;
            case LANG_UKRAINIAN:
                return LANG_UKRAINIAN;
            case LANG_POLISH:
                return LANG_POLISH;
            case LANG_CZECH:
                return LANG_CZECH;
            case LANG_HEBREW:
            case "iw":
                return LANG_HEBREW;
            default:
                return DEFAULT_LANGUAGE;
        }
    }
}
