# Imagen base o modelo para el contenedor de nuestro proyecto
#Para los proyectos de java
FROM eclipse-temurin:17-jdk-alpine


#Informar en que puerto funcionara nuestro contenedor
EXPOSE 9000

#Definir el directorio raiz del contenedor
WORKDIR /root

# Cipiar y pegar archivos al contenedor
COPY ./pom.xml /root

#Meter maven al contenedor
COPY ./.mvn /root/.mvn
COPY ./mvnw /root

# DESCARGAR LAS DEPENDENCIAS NECESARIAS PARA EL FUNCUIONAMIENTO DEL PROYECTO
RUN ./mvnw dependency:go-offline


#Copiar el codigo fuente del proyecto al contenedor
COPY ./src /root/src

#Construir la aplicacion
RUN ./mvnw clean install -DskipTests

#Levantar el proyecto cuando el contenedor inicie
ENTRYPOINT [ "java", "-jar", "target/Autos-0.0.1-SNAPSHOT.jar" ] 