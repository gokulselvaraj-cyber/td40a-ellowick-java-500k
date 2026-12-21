FROM eclipse-temurin:21-jre
WORKDIR /app
COPY out/ /app/out/
CMD ["java", "-cp", "out", "com.vantersea.app.VTSMain"]
