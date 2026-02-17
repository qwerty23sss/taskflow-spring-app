#!/bin/bash

echo "========================================="
echo "TaskFlow Spring Boot App"
echo "========================================="
echo ""

# Проверка Java
echo "Проверка Java..."
if ! command -v java &> /dev/null
then
    echo "❌ Java не найдена! Установите JDK 17 или выше"
    echo "Скачать: https://adoptium.net/"
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | head -n 1 | awk -F '"' '{print $2}' | awk -F '.' '{print $1}')
echo "✅ Java версия: $JAVA_VERSION"

if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "⚠️  Требуется Java 17 или выше, у вас: $JAVA_VERSION"
    exit 1
fi
echo ""

# Проверка Maven
echo "Проверка Maven..."
if ! command -v mvn &> /dev/null
then
    echo "❌ Maven не найден! Установите Maven"
    echo "Скачать: https://maven.apache.org/download.cgi"
    exit 1
fi

MVN_VERSION=$(mvn -version | head -n 1)
echo "✅ $MVN_VERSION"
echo ""

# Сборка проекта
echo "========================================="
echo "Сборка проекта..."
echo "========================================="
mvn clean package -DskipTests

if [ $? -ne 0 ]; then
    echo ""
    echo "❌ Ошибка сборки проекта!"
    exit 1
fi

echo ""
echo "========================================="
echo "✅ Сборка успешна!"
echo "========================================="
echo ""
echo "Запуск TaskFlow..."
echo ""
echo "🌐 Веб-интерфейс: http://localhost:8080"
echo "🔌 REST API: http://localhost:8080/api/tasks"
echo "🗄️  H2 Console: http://localhost:8080/h2-console"
echo ""
echo "Для остановки нажмите Ctrl+C"
echo "========================================="
echo ""

# Запуск приложения
mvn spring-boot:run
