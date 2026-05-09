FROM --platform=$BUILDPLATFORM maven:3.8-openjdk-8 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests -B

FROM tomcat:8.5-jdk8-openjdk
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=builder /app/target/pet-adoption.war /usr/local/tomcat/webapps/ROOT.war

ENV JAVA_OPTS="-Dfile.encoding=UTF-8"

RUN sed -i 's/<Connector port="8080"/<Connector port="8080" URIEncoding="UTF-8"/' /usr/local/tomcat/conf/server.xml

EXPOSE 8080
CMD ["catalina.sh", "run"]
