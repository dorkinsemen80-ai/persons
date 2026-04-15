<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Музыканты</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>
    <jsp:include page="/views/header.jsp"/>
    
    <div class="container">
        <br><br>
        <h2>Список музыкантов</h2>
        
        <table class="table table-striped">
    <thead>
        <tr>
            <th>ID</th>
            <th>ФИО</th>
            <th>Псевдоним</th>
            <th>Дата рождения</th>
            <th>Страна</th>
            <th>Альбом</th>
            <th>Действия</th> <!-- Новая колонка -->
        </tr>
    </thead>
    <tbody>
        <c:forEach var="artist" items="${artists}">
            <tr>
                <td>${artist.id}</td>
                <td>${artist.fullName}</td>
                <td>${artist.pseudonym}</td>
                <td>${artist.birthDate}</td>
                <td>${artist.country}</td>
                <td>${artist.album != null ? artist.album.title : 'Нет альбома'}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/editArtist?id=${artist.id}" 
                       class="btn btn-sm btn-warning">Редактировать</a>
                    <a href="${pageContext.request.contextPath}/deleteArtist?id=${artist.id}" 
                       class="btn btn-sm btn-danger" 
                       onclick="return confirm('Вы уверены, что хотите удалить этого музыканта?')">Удалить</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>
        
        <!-- Форма добавления нового музыканта -->
        <form method="POST" action="">
            <h3>Новый музыкант</h3>
            
            <div class="mb-3">
                <label for="fullName" class="col-form-label">ФИО</label>
                <input type="text" class="form-control" id="fullName" name="fullName"/>
            </div>
            
            <div class="mb-3">
                <label for="pseudonym" class="col-form-label">Псевдоним</label>
                <input type="text" class="form-control" id="pseudonym" name="pseudonym"/>
            </div>
            
            <div class="mb-3">
                <label for="birthDate" class="col-form-label">Дата рождения</label>
                <input type="text" class="form-control" id="birthDate" name="birthDate"/>
            </div>
            
            <div class="mb-3">
                <label for="country" class="col-form-label">Страна</label>
                <input type="text" class="form-control" id="country" name="country"/>
            </div>
            
            <div class="mb-3">
                <label for="album" class="col-form-label">Альбом</label>
                <select name="album" class="form-control" id="album">
                    <option>Выберите альбом</option>
                    <c:forEach var="album" items="${albums}">
                        <option value="${album}">
                            <c:out value="${album.title}"></c:out>
                        </option>
                    </c:forEach>
                </select>
            </div>
            
            <p>
                <button type="submit" class="btn btn-primary">Добавить</button>
            </p>
        </form>
    </div>
    
    <jsp:include page="/views/footer.jsp"/>
</body>
</html>