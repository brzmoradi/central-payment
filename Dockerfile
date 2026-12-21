ARG BASE_IMAGE
FROM ${BASE_IMAGE}

LABEL application = "central-payment"

WORKDIR /app

ENV TZ=Asia/Tehran

RUN mkdir -p /u01/log /usr/local/tomcat/logs /usr/local/tomcat/temp

COPY target/*.jar /app/api.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/api.jar"]