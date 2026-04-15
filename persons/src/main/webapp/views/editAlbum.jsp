<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Редактировать альбом</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>
    <jsp:include page="/views/header.jsp"/>
    
    <div class="container">
        <br><br>
        <h2>Редактировать альбом</h2>
        
        <form method="POST" action="${pageContext.request.contextPath}/editAlbum">
            <input type="hidden" name="id" value="${album.id}"/>
            
            <div class="mb-3">
                <label for="title" class="col-form-label">Название альбома</label>
                <input type="text" class="form-control" id="title" name="title" 
                       value="${album.title}" required/>
            </div>
            
            <div class="mb-3">
                <label for="releaseYear" class="col-form-label">Год выхода</label>
                <input type="number" class="form-control" id="releaseYear" name="releaseYear" 
                       value="${album.releaseYear}"/>
            </div>
            
            <div class="mb-3">
                <label for="trackCount" class="col-form-label">Количество композиций</label>
                <input type="number" class="form-control" id="trackCount" name="trackCount" 
                       value="${album.trackCount}"/>
            </div>
            
            <button type="submit" class="btn btn-primary">Сохранить</button>
            <a href="${pageContext.request.contextPath}/albums" class="btn btn-secondary">Отмена</a>
        </form>
    </div>
    
    <jsp:include page="/views/footer.jsp"/>
</body>
</html>
