package com.iprody.app;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;
import java.util.Locale;
import java.util.TimeZone;

@Configuration
@EnableWebMvc
@EnableTransactionManagement  // Для управления транзакциями через @Transactional
@EnableCaching               // Активация кэширования
@ComponentScan(basePackages = {
        "com.iprody.app.service",
        "com.iprody.app.dao",
        "com.iprody.app.controller",
        "com.iprody.app.security"
})
@Import({
        DatabaseConfig.class,     // Настройки подключения к БД
        WebConfig.class,          // MVC-конфигурация
        SecurityConfig.class      // Spring Security
})
public class AppConfig {

    /**
     * Настройка маппера для преобразования DTO <-> Entity
     */
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setFieldMatchingEnabled(true)
                .setSkipNullEnabled(true);
        return mapper;
    }

    /**
     * Кодировщик паролей с силой хеширования 12
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    /**
     * Локализация сообщений (i18n)
     */
    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource source = new ReloadableResourceBundleMessageSource();
        source.setBasename("classpath:messages");
        source.setDefaultEncoding("UTF-8");
        source.setCacheSeconds(300);
        return source;
    }

    /**
     * Настройка локали по умолчанию
     */
    @Bean
    public LocaleResolver localeResolver() {
        SessionLocaleResolver resolver = new SessionLocaleResolver();
        resolver.setDefaultLocale(Locale.forLanguageTag("ru-RU"));
        resolver.setDefaultTimeZone(TimeZone.getTimeZone("Europe/Moscow"));
        return resolver;
    }

}
