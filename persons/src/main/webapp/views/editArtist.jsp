<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Редактировать музыканта</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>
    <jsp:include page="/views/header.jsp"/>
    
    <div class="container">
        <br><br>
        <h2>Редактировать музыканта</h2>
        
        <form method="POST" action="${pageContext.request.contextPath}/editArtist">
            <input type="hidden" name="id" value="${artist.id}"/>
            
            <div class="mb-3">
                <label for="fullName" class="col-form-label">ФИО</label>
                <input type="text" class="form-control" id="fullName" name="fullName" 
                       value="${artist.fullName}" required/>
            </div>
            
            <div class="mb-3">
                <label for="pseudonym" class="col-form-label">Псевдоним</label>
                <input type="text" class="form-control" id="pseudonym" name="pseudonym" 
                       value="${artist.pseudonym}"/>
            </div>
            
            <div class="mb-3">
                <label for="birthDate" class="col-form-label">Дата рождения</label>
                <input type="text" class="form-control" id="birthDate" name="birthDate" 
                       value="${artist.birthDate}"/>
            </div>
            
            <div class="mb-3">
                <label for="country" class="col-form-label">Страна</label>
                <input type="text" class="form-control" id="country" name="country" 
                       value="${artist.country}"/>
            </div>
            
            <div class="mb-3">
                <label for="album" class="col-form-label">Альбом</label>
                <select name="album" class="form-control" id="album">
                    <option>Выберите альбом</option>
                    <c:forEach var="album" items="${albums}">
                        <option value="${album}" 
                                ${artist.idAlbum == album.id ? 'selected' : ''}>
                            <c:out value="${album.title}"></c:out>
                        </option>
                    </c:forEach>
                </select>
            </div>
            
            <button type="submit" class="btn btn-primary">Сохранить</button>
            <a href="${pageContext.request.contextPath}/artists" class="btn btn-secondary">Отмена</a>
        </form>
    </div>
    
    <jsp:include page="/views/footer.jsp"/>
</body>
</html>