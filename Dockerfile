FROM eclipse-temurin:25-jre

WORKDIR /app

# Create non-root user
RUN groupadd --system spring \
    && useradd --system --gid spring spring

COPY --chown=spring:spring build/libs/app.jar app.jar

USER spring:spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
