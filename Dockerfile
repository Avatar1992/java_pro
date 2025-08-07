FROM openjdk:17-jdk-alpine

WORKDIR /app

copy UserInputExample.java /app

RUN javac UserInputExample.java

CMD ["java","UserInputExample"]



