# Usamos Java 21 sobre Alpine para que la imagen sea ligera
FROM eclipse-temurin:21-jdk-alpine

# Directorio donde vivirá la app dentro del contenedor
WORKDIR /app

# Copiamos el JAR generado (asegúrate de correr mvn package antes)
COPY target/*.jar app.jar

# Comando para arrancar el microservicio
ENTRYPOINT ["java", "-jar", "app.jar"]