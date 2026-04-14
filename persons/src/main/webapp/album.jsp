<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="domain.Album"%>

<%
// Тестовые данные
Album a1 = new Album(1L, "Abbey Road", 1969, 17);
Album a2 = new Album(2L, "The Dark Side of the Moon", 1973, 10);
Album a3 = new Album(3L, "Thriller", 1982, 9);
Album a4 = new Album(4L, "Back in Black", 1980, 10);
Album[] albums = new Album[]{a1, a2, a3, a4};
pageContext.setAttribute("albums", albums);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Альбомы</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <script defer src="js/jquery-3.6.4.js"></script>
    <script defer src="js/bootstrap.bundle.min.js"></script>
</head>
<body>
    <div class="container-fluid">
        <jsp:include page="/views/header.jsp"/>
        
        <div class="container-fluid">
            <div class="row justify-content-start">
                <!-- Таблица альбомов -->
                <div class="col-8 border bg-light px-4">
                    <h3>Список альбомов</h3>
                    <table class="table">
                        <thead>
                            <th scope="col">Код</th>
                            <th scope="col">Название</th>
                            <th scope="col">Год выхода</th>
                            <th scope="col">Кол-во композиций</th>
                            <th scope="col">Редактировать</th>
                            <th scope="col">Удалить</th>
                        </thead>
                        <tbody>
                            <c:forEach var="album" items="${albums}">
                                <tr>
                                    <td>${album.getId()}</td>
                                    <td>${album.getTitle()}</td>
                                    <td>${album.getReleaseYear()}</td>
                                    <td>${album.getTrackCount()}</td>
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
                
                <!-- Форма добавления альбома -->
                <div class="col-4 border px-4">
                    <form method="POST" action="">
                        <h3>Новый альбом</h3>
                        <div class="mb-3">
                            <br>
                            <label for="inputTitle" class="col-sm-3 col-form-label">Название</label>
                            <div class="col-sm-9">
                                <input type="text" name="inputTitle" class="form-control" id="inputTitle"/>
                            </div>
                        </div>
                        <div class="mb-3">
                            <label for="inputYear" class="col-sm-3 col-form-label">Год</label>
                            <div class="col-sm-9">
                                <input type="number" name="inputYear" class="form-control" id="inputYear"/>
                            </div>
                        </div>
                        <div class="mb-3">
                            <label for="inputTracks" class="col-sm-3 col-form-label">Треки</label>
                            <div class="col-sm-9">
                                <input type="number" name="inputTracks" class="form-control" id="inputTracks"/>
                            </div>
                        </div>
                        <p>
                            <br>
                            <button type="submit" class="btn btn-primary">Добавить</button>
                            <br><br>
                        </p>
                    </form>
                </div>
            </div>
        </div>
        
        <jsp:include page="/views/footer.jsp"/>
    </div>
</body>
</html>