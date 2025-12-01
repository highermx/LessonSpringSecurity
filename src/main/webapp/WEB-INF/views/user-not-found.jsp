<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Ошибка поиска</title>
    <link rel="stylesheet" href="/static/css/error.css">
</head>
<body>
    <div class="error-container">
        <div class="alert alert-danger" role="alert">
            <h4 class="alert-heading">Пользователь не найден!</h4>
            <p>
                Пользователь с ID <strong>${userId}</strong> не существует в системе.
            </p>
            <hr>
            <p class="mb-0">
                <a href="/users" class="alert-link">Попробуйте другой ID</a>
                или вернитесь к списку пользователей
            </p>
        </div>

        <div class="text-center mt-4">
            <img src="/static/images/404.png"
                 alt="Not Found"
                 class="error-image">
        </div>
    </div>
</body>
</html>