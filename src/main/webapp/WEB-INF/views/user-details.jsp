<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Профиль пользователя</title>
    <link rel="stylesheet" href="/static/css/details.css">
</head>
<body>
    <div class="container">
        <h3 class="mb-4">Детальная информация</h3>

        <div class="card">
            <div class="card-header">
                Пользователь #<c:out value="${user.id}"/>
            </div>
            <div class="card-body">
                <dl class="row">
                    <dt class="col-sm-3">Полное имя:</dt>
                    <dd class="col-sm-9"><c:out value="${user.name}"/></dd>

                    <dt class="col-sm-3">Email:</dt>
                    <dd class="col-sm-9"><c:out value="${user.email}"/></dd>

                    <c:if test="${not empty user.address}">
                        <dt class="col-sm-3">Адрес:</dt>
                        <dd class="col-sm-9">
                            ул. <c:out value="${user.address.street}"/>,
                            г. <c:out value="${user.address.city}"/>
                        </dd>
                    </c:if>
                </dl>

                <a href="/users" class="btn btn-secondary">
                    ← Вернуться к списку
                </a>
            </div>
        </div>
    </div>
</body>
</html>