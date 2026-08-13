# Stage 1: Build da aplicação utilizando Maven e Java 21
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Copia os arquivos de configuração do Maven para cache de dependências
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN chmod +x mvnw

# Baixa as dependências offline
RUN ./mvnw dependency:go-offline -B

# Copia os fontes e compila o projeto gerando o JAR
COPY src ./src
RUN ./mvnw clean package -DskipTests

# Stage 2: Imagem final leve para execução
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copia o JAR gerado do estágio de build
COPY --from=build /app/target/str-consumer-0.0.1-SNAPSHOT.jar app.jar

# Porta exposta da aplicação (Spring Boot listener)
EXPOSE 8100

ENTRYPOINT ["java", "-jar", "app.jar"]
