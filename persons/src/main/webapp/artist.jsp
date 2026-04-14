<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="domain.Album"%>
<%@ page import="domain.Artist"%>

<%
// Тестовые данные - альбомы
Album a1 = new Album(1L, "Abbey Road", 1969, 17);
Album a2 = new Album(2L, "The Dark Side of the Moon", 1973, 10);
Album a3 = new Album(3L, "Thriller", 1982, 9);
Album[] albums = new Album[]{a1, a2, a3};
pageContext.setAttribute("albums", albums);

// Тестовые данные - музыканты
Artist m1 = new Artist(1L, "The Beatles", "Beatles", "1960", "UK", 1L, a1);
Artist m2 = new Artist(2L, "Pink Floyd", "Pink Floyd", "1965", "UK", 2L, a2);
Artist m3 = new Artist(3L, "Michael Jackson", "MJ", "1958", "USA", 3L, a3);
Artist m4 = new Artist(4L, "AC/DC", "AC/DC", "1973", "Australia", null, null);
Artist[] artists = new Artist[]{m1, m2, m3, m4};
pageContext.setAttribute("artists", artists);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Музыканты</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <script defer src="js/jquery-3.6.4.js"></script>
    <script defer src="js/bootstrap.bundle.min.js"></script>
</head>
<body>
    <div class="container-fluid">
        <jsp:include page="/views/header.jsp"/>
        
        <div class="container-fluid">
            <div class="row justify-content-start">
                <!-- Таблица музыкантов -->
                <div class="col-8 border bg-light px-4">
                    <h3>Список музыкантов</h3>
                    <table class="table">
                        <thead>
                            <th scope="col">Код</th>
                            <th scope="col">ФИО</th>
                            <th scope="col">Псевдоним</th>
                            <th scope="col">Дата рождения</th>
                            <th scope="col">Страна</th>
                            <th scope="col">Альбом</th>
                            <th scope="col">Редактировать</th>
                            <th scope="col">Удалить</th>
                        </thead>
                        <tbody>
                            <c:forEach var="artist" items="${artists}">
                                <tr>
                                    <td>${artist.getId()}</td>
                                    <td>${artist.getFullName()}</td>
                                    <td>${artist.getPseudonym()}</td>
                                    <td>${artist.getBirthDate()}</td>
                                    <td>${artist.getCountry()}</td>
                                    <td>${artist.getAlbum() != null ? artist.getAlbum().getTitle() : "-"}</td>
                                    <!-- Вместо текущих кнопок редактирования и удаления -->
<!-- Вместо ссылок с href -->
<td width="20">
    <button type="button" class="btn btn-outline-primary" disabled>
        <img alt="Редактировать" src="images/icon-edit.png" width="20">
    </button>
</td>
<td width="20">
    <button type="button" class="btn btn-outline-primary" disabled>
        <img alt="Удалить" src="images/icon-delete.png" width="20">
    </button>
</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                
                <!-- Форма добавления музыканта -->
                <div class="col-4 border px-4">
                    <form method="POST" action="">
                        <h3>Новый музыкант</h3>
                        
                        <div class="mb-3 row">
                            <label for="fullname" class="col-sm-3 col-form-label">ФИО</label>
                            <div class="col-sm-9">
                                <input type="text" class="form-control" id="fullname" name="fullname"/>
                            </div>
                        </div>
                        
                        <div class="mb-3 row">
                            <label for="pseudonym" class="col-sm-3 col-form-label">Псевдоним</label>
                            <div class="col-sm-9">
                                <input type="text" class="form-control" id="pseudonym" name="pseudonym"/>
                            </div>
                        </div>
                        
                        <div class="mb-3 row">
                            <label for="rolename" class="col-sm-3 col-form-label">Альбом</label>
                            <div class="col-sm-9">
                                <select name="album" class="form-control">
                                    <option>Выберите альбом</option>
                                    <c:forEach var="album" items="${albums}">
                                        <option value="${album}">
                                            <c:out value="${album.getTitle()}"></c:out>
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        
                        <div class="mb-3 row">
                            <label for="birthdate" class="col-sm-3 col-form-label">Дата рождения</label>
                            <div class="col-sm-9">
                                <input type="text" class="form-control" id="birthdate" name="birthdate"/>
                            </div>
                        </div>
                        
                        <div class="mb-3 row">
                            <label for="country" class="col-sm-3 col-form-label">Страна</label>
                            <div class="col-sm-9">
                                <input type="text" class="form-control" id="country" name="country"/>
                            </div>
                        </div>
                        
                        <p>
                            <br>
                            <button type="submit" class="btn btn-primary">Добавить</button>
                        </p>
                    </form>
                </div>
            </div>
        </div>
        
        <jsp:include page="/views/footer.jsp"/>
    </div>
</body>
</html>