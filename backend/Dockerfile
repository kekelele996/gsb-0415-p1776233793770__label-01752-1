FROM --platform=$BUILDPLATFORM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests -B

FROM tomcat:10.1.19-jdk17-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/pet-adoption.war /usr/local/tomcat/webapps/ROOT.war
ENV CATALINA_OPTS="-Xmx512m"
EXPOSE 8080
CMD ["catalina.sh", "run"]
