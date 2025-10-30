# 1️⃣ Базовый образ с Maven и JDK
FROM maven:3.9.11-eclipse-temurin-21

# 2️⃣ Устанавливаем рабочую директорию внутри контейнера
WORKDIR /Javation

# 3️⃣ Копируем файлы проекта (pom.xml и исходники)
COPY pom.xml .
COPY src ./src

# 4️⃣ Собираем проект (создаём .jar файл)
RUN mvn clean package -DskipTests

# 5️⃣ Запускаем собранный jar-файл
CMD ["java", "-jar", "target/javation-0.0.1-SNAPSHOT.jar"]

