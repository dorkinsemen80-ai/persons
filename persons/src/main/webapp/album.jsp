<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Альбомы</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>
    <jsp:include page="/views/header.jsp"/>
    
    <div class="container">
        <br><br>
        <h2>Список альбомов</h2>
        
        <table class="table table-striped">
    <thead>
        <tr>
            <th>ID</th>
            <th>Название</th>
            <th>Год выхода</th>
            <th>Количество композиций</th>
            <th>Действия</th> <!-- Новая колонка -->
        </tr>
    </thead>
    <tbody>
        <c:forEach var="album" items="${albums}">
            <tr>
                <td>${album.id}</td>
                <td>${album.title}</td>
                <td>${album.releaseYear}</td>
                <td>${album.trackCount}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/editAlbum?id=${album.id}" 
                       class="btn btn-sm btn-warning">Редактировать</a>
                    <a href="${pageContext.request.contextPath}/deleteAlbum?id=${album.id}" 
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('Вы уверены, что хотите удалить этот альбом?')">Удалить</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>
        
        <!-- Форма добавления нового альбома -->
        <form method="POST" action="">
            <h3>Новый альбом</h3>
            <div class="mb-3">
                <label for="inputAlbumTitle" class="col-form-label">Название альбома</label>
                <input type="text" name="inputAlbumTitle" class="form-control" id="inputAlbumTitle"/>
            </div>
            <p>
                <button type="submit" class="btn btn-primary">Добавить</button>
            </p>
        </form>
    </div>
    
   <jsp:include page="/views/footer.jsp"/>
</body>
</html>