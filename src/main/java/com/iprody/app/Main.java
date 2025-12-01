package com.iprody.app;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {

            // Инициализация сервиса через контекст
            UserService userService = context.getBean(UserService.class);

            // Создание тестового пользователя
            User testUser = new User();
            testUser.setName("Иван Петров");
            testUser.setEmail("ivan@example.com");

            // Сохранение пользователя (пример)
            userService.createUser(testUser);

            // Получение пользователя по ID
            User foundUser = userService.getBasicUserById(1L);
            System.out.println("Найден пользователь: " + foundUser.getName());

            // Поиск по email
            User emailUser = userService.findByEmail("ivan@example.com")
                    .orElseThrow();
            System.out.println("Email подтвержден: " + emailUser.getEmail());
        }
    }
}