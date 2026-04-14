<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Редактирование музыканта</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>
    <div class="container-fluid">
        <jsp:include page="/views/header.jsp"/>
        
        <div class="container mt-4">
            <h2>Редактирование музыканта</h2>
            <form method="POST" action="/persons/editArtist">
                <input type="hidden" name="id" value="${artist.id}"/>
                
                <div class="mb-3">
                    <label class="form-label">ФИО</label>
                    <input type="text" class="form-control" name="fullName" value="${artist.fullName}"/>
                </div>
                
                <div class="mb-3">
                    <label class="form-label">Псевдоним</label>
                    <input type="text" class="form-control" name="pseudonym" value="${artist.pseudonym}"/>
                </div>
                
                <div class="mb-3">
                    <label class="form-label">Дата рождения</label>
                    <input type="text" class="form-control" name="birthDate" value="${artist.birthDate}"/>
                </div>
                
                <div class="mb-3">
                    <label class="form-label">Страна</label>
                    <input type="text" class="form-control" name="country" value="${artist.country}"/>
                </div>
                
                <button type="submit" class="btn btn-primary">Сохранить</button>
                <a href="/persons/artist" class="btn btn-secondary">Отмена</a>
            </form>
        </div>
        
        <jsp:include page="/views/footer.jsp"/>
    </div>
</body>
</html>