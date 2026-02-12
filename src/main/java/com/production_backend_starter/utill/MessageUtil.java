package com.production_backend_starter.utill;

import com.production_backend_starter.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class MessageUtil {

    private final MessageSource messageSource;
    private final RequestInfoUtil requestInfoUtil;

    public String getMessage(String key) {
        return getMessage(key, null);
    }

    public String getMessage(String key, Object... args) {
        return messageSource.getMessage(key, args, resolveLocale());
    }

    private Locale resolveLocale() {
        return Optional.ofNullable(requestInfoUtil.getCurrentUser())
                .map(User::getLocale)
                .map(Locale::forLanguageTag)
                .orElse(LocaleContextHolder.getLocale());
    }
}
