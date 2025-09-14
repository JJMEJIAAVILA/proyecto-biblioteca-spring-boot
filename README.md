# 📚 Proyecto Biblioteca - API REST en Spring Boot
Aplicación **Spring Boot** para la gestión de una biblioteca, que permite administrar libros, revistas y DVDs a través de una API REST. Este proyecto fue desarrollado como una práctica de **Java** y **Spring Boot**, con un enfoque en el análisis de calidad de código con **SonarQube**.

---

## 🚀 Tecnologías Utilizadas
* **Java 17**
* **Spring Boot 3** (Spring Web, Spring Data JPA, H2 Database)
* **Maven**
* **SonarQube** para análisis de calidad de código
* **Docker** para ejecutar SonarQube localmente (opcional)

---

## 📂 Estructura del Proyecto
biblioteca/
├─ src/main/java/com/biblioteca/
│ ├─ controller/ # Controladores REST
│ ├─ model/ # Entidades JPA (Libro, Dvd)
│ └─ repository/ # Interfaces Repository (Spring Data JPA)
├─ src/main/resources/
│ └─ application.properties
├─ pom.xml # Configuración Maven
└─ README.md

-
---

## ⚙️ Configuración y Ejecución

###  Clonar el proyecto

git clone [https://github.com/tuusuario/biblioteca.git](https://github.com/tuusuario/biblioteca.git)
cd biblioteca
2️⃣ Compilar y ejecutar la aplicación
Bash

mvn clean install
mvn spring-boot:run
La API estará disponible en: http://localhost:8080

Endpoints de ejemplo:

GET /libros

GET /dvds

POST /libros (JSON con datos del libro)

POST /dvds (JSON con datos del DVD)

🔍 Análisis de Calidad con SonarQube
Requisitos Previos
Docker instalado

Maven instalado

Pasos
Levantar SonarQube con Docker

Bash

docker run -d --name sonarqube -p 9000:9000 sonarqube:latest
Accede a http://localhost:9000. Usuario y contraseña por defecto: admin / admin.

Crear un proyecto en SonarQube

Nombre: biblioteca

Generar un token de análisis.

Ejecutar el análisis desde Maven
Utiliza el siguiente comando en la terminal, reemplazando TU_TOKEN_GENERADO con el token que has creado. Este comando está optimizado para funcionar correctamente en Windows.

Bash

mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:4.0.0.4121:sonar -Dsonar.projectKey=biblioteca -Dsonar.host.url=http://localhost:9000 -Dsonar.token=TU_TOKEN_GENERADO
Una vez que finalice, la consola mostrará:

[INFO] ANALYSIS SUCCESSFUL
Y podrás revisar el dashboard en: http://localhost:9000/dashboard?id=biblioteca

📝 Resultados del Análisis
SonarQube proporcionará un análisis detallado sobre:

Bugs y Vulnerabilidades

Code Smells

Métricas de Cobertura de pruebas, Duplicación de código, Complejidad, etc.

🧩 Próximos Pasos
Implementar pruebas unitarias robustas para aumentar la cobertura.

Desplegar la aplicación en un servidor o servicio en la nube (ej. AWS, Heroku).

Integrar CI/CD para un análisis automático en cada commit.


---
### 📸 Capturas de Pantalla

 1. Funcionamiento de Docker con SonarQube
![Dashboard SonarQube](img/DOKER_CONECTADO.jpg)

2. Análisis exitoso en IntelliJ
![Dashboard SonarQube](img/respuesta_exitosa_intelij.jpg)

3. Resultado del análisis en SonarQub
![Dashboard SonarQube](img/sonarqube_respuesta.jpg)

---

📄 Licencia
Este proyecto es de código abierto con fines académicos. Siéntete libre de usarlo para aprendizaje.


¡Gracias por visitar este proyecto! Si tienes alguna pregunta o sugerencia, no dudes en contactarme.