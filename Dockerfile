FROM maven:3.10.2-eclipse-temurin-17

WORKDIR /app

COPY pom.xml .

RUN mvn -B dependency:go-offline

COPY src ./src

CMD ["mvn", "-B", "test"]