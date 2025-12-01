<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Список пользователей</title>
    <link rel="stylesheet" href="/static/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-4">
        <h2>Управление пользователями</h2>

        <table class="table table-hover">
            <thead class="thead-dark">
                <tr>
                    <th>ID</th>
                    <th>Имя</th>
                    <th>Email</th>
                    <th>Действия</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${users}" var="user">
                    <tr>
                        <td>${user.id}</td>
                        <td><c:out value="${user.name}"/></td>
                        <td><c:out value="${user.email}"/></td>
                        <td>
                            <div class="btn-group">
                                <a href="/users/${user.id}"
                                   class="btn btn-primary btn-sm">Подробнее</a>
                                <a href="/users/basic/${user.id}"
                                   class="btn btn-info btn-sm">Базовая информация</a>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <c:if test="${empty users}">
            <div class="alert alert-warning">
                Нет зарегистрированных пользователей
            </div>
        </c:if>
    </div>
</body>
</html>