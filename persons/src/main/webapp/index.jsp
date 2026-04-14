<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <!-- Настройка viewport-->
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <!-- Bootstrap CSS-->
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <title>Управление музыкантами и альбомами</title>
</head>
<body>
    <div class="container-fluid">
        <!-- Подключаем шапку -->
        <jsp:include page="/views/header.jsp"/>
        
        <div class="container">
            <br><br><br>
            <div class="list-group text-center py-3 px-3">
                <h2>Функции системы</h2>
                <!-- Используем div вместо ul для нажимаемых кнопок -->
                <div class="list-group list-group-flush">
                    <a href="#" class="list-group-item list-group-item-action list-group-item-primary py-3">
                        <strong>🎵 Музыканты</strong>
                    </a>
                    <a href="#" class="list-group-item list-group-item-action list-group-item-info py-3">
                        <strong>💿 Альбомы</strong>
                    </a>
                </div>
            </div>
            <br><br>
        </div>
        
        <!-- Подключаем подвал пепе -->
        <jsp:include page="/views/footer.jsp"/>
    </div>
    
    <!-- jQuery-->
    <script src="js/jquery-3.6.4.js"></script>
    <!-- Bootstrap JS+ Popper JS-->
    <script defer src="js/bootstrap.bundle.min.js"></script>
</body>
</html>