# ---------- Этап 1: Сборка ----------
FROM maven:3.9.11-eclipse-temurin-21 AS build

WORKDIR /Javation

# Копирую pom.xml и качаю зависимости
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Копирую исходники и собираю проект
COPY src ./src
RUN mvn clean package -DskipTests

# ---------- Этап 2: Запуск ----------
FROM eclipse-temurin:21-jdk

WORKDIR /Javation

# Копирую только собранный jar из первого контейнера
COPY --from=build /Javation/target/*.jar app.jar

# Запускаем приложение
ENTRYPOINT ["java", "-jar", "app.jar"]

