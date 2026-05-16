FROM gradle:7.5.0-jdk17
WORKDIR /opt/app

#COPY gradlew .
#COPY gradle ./gradle
#COPY build.gradle .
#COPY settings.gradle .

# Copy the source code into the container
#COPY src ./src

# Give execute permissions to gradlew
RUN #chmod +x ./gradlew

RUN #./gradlew clean assemble

COPY ./build/libs/school-0.0.1-SNAPSHOT.jar ./

ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar school-0.0.1-SNAPSHOT.jar"]