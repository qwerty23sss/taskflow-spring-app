@echo off
chcp 65001 >nul 2>nul
cls

echo =========================================
echo TaskFlow Spring Boot App
echo =========================================
echo.

REM Проверка Java
echo Проверка Java...
java -version 2>&1
if %errorlevel% neq 0 (
    echo.
    echo ❌ ОШИБКА: Java не найдена!
    echo.
    echo Установите JDK 17 или выше:
    echo https://adoptium.net/
    echo.
    echo После установки перезагрузите компьютер.
    echo.
    pause
    exit /b 1
)

echo ✅ Java установлена
echo.

REM Проверка Maven
echo Проверка Maven...
mvn -version 2>&1
if %errorlevel% neq 0 (
    echo.
    echo ❌ ОШИБКА: Maven не найден!
    echo.
    echo Установите Apache Maven:
    echo https://maven.apache.org/download.cgi
    echo.
    echo Инструкция по установке в файле WINDOWS_GUIDE.md
    echo.
    pause
    exit /b 1
)

echo ✅ Maven установлен
echo.

REM Сборка проекта
echo =========================================
echo Сборка проекта...
echo =========================================
echo.
echo Пожалуйста, подождите...
echo Первая сборка может занять несколько минут
echo (скачивание зависимостей из интернета)
echo.

call mvn clean package -DskipTests

if %errorlevel% neq 0 (
    echo.
    echo =========================================
    echo ❌ ОШИБКА СБОРКИ!
    echo =========================================
    echo.
    echo Возможные причины:
    echo 1. Нет подключения к интернету
    echo 2. Не хватает прав доступа
    echo 3. Неправильная структура проекта
    echo.
    echo Попробуйте:
    echo 1. Проверьте интернет соединение
    echo 2. Запустите как администратор
    echo 3. Удалите папку target и попробуйте снова
    echo.
    pause
    exit /b 1
)

echo.
echo =========================================
echo ✅ Сборка успешна!
echo =========================================
echo.
echo Запуск TaskFlow...
echo.
echo 🌐 Веб-интерфейс: http://localhost:8080
echo 🔌 REST API: http://localhost:8080/api/tasks
echo 🗄️  H2 Console: http://localhost:8080/h2-console
echo.
echo Для остановки нажмите Ctrl+C
echo =========================================
echo.

REM Запуск приложения
call mvn spring-boot:run

pause
