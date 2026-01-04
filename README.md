MyLogin – Sistema de Login Java Maven WebApp

Proyecto Java Web desarrollado con Maven, Apache Tomcat 10.1 y MySQL, que implementa un sistema básico de autenticación de usuarios mediante Servlets y JSP.
Este proyecto sienta las bases para un futuro sistema de gestión de clientes para la empresa My Construction.

📌 Descripción del proyecto

El sistema permite validar credenciales de usuario almacenadas en una base de datos MySQL y gestionar sesiones de usuario en una aplicación web Java.

Flujo general:
El usuario accede a la página de login.
Ingresa nombre de usuario y contraseña.
El servlet procesa la solicitud.
Se valida la información contra la base de datos.
Si las credenciales son correctas, el usuario accede al sistema.
En caso contrario, se muestra un mensaje de error.

🧱 Tecnologías utilizadas
Java: 17
Maven: Gestión de dependencias y build
Apache Tomcat: 10.1.x (Jakarta EE)
Jakarta Servlet API: 6.0
JSP: Interfaz de usuario
MySQL: Base de datos relacional
JDBC: Conexión a base de datos

📂 Estructura del proyecto
mylogin/

├── src/

│   ├── main/

│   │   ├── java/

│   │   │   └── com/mycompany/app/mylogin/

│   │   │       ├── Authenticator.java

│   │   │       ├── DatabaseConnection.java

│   │   │       ├── LoginServlet.java

│   │   │       └── LogoutServlet.java

│   │   ├── webapp/

│   │   │   ├── login.jsp

│   │   │   ├── home.jsp

│   │   │   └── WEB-INF/

│   │   │       └── web.xml (opcional)

│   └── test/

├── pom.xml

└── README.md

🗄️ Base de datos
Nombre de la base de datos
logindb

Tabla usuario
  CREATE TABLE usuario (
      Rut VARCHAR(12) PRIMARY KEY,
      Username VARCHAR(50) NOT NULL,
      Password VARCHAR(50) NOT NULL
  );

Ejemplo de registro
  INSERT INTO usuario (Rut, Username, Password)
  VALUES ('12345678-9', 'juanp', 'pass');

⚙️ Configuración de la conexión a la base de datos

Clase DatabaseConnection.java:

    private static final String URL = "jdbc:mysql://localhost:3306/logindb";
    private static final String USER = "USUARIO_MYSQL"
    private static final String PASSWORD = "PASSWORD_MYSQL"

⚠️ Importante:
El driver MySQL Connector/J debe estar solo dentro del proyecto (WEB-INF/lib) y NO en el directorio lib de Tomcat para evitar conflictos de ClassLoader.

📦 Dependencias Maven principales

    <dependency>
        <groupId>jakarta.servlet</groupId>
        <artifactId>jakarta.servlet-api</artifactId
        <version>6.0.0</version>
        <scope>provided</scope>
    </dependency>
    
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <version>8.0.33</version>
    </dependency>

▶️ Compilación y despliegue
Compilar el proyecto
Desde la raíz del proyecto:
mvn clean package

Esto generará el archivo: 
target/mylogin-1.0-SNAPSHOT.war

Despliegue en Tomcat
Usar NetBeans (Deploy automático) o Copiar manualmente el .war a: 
TOMCAT_HOME/webapps/


Acceder a la aplicación en: http://localhost:8080/mylogin/login

🔐 Gestión de sesión

Al autenticar correctamente:
Se crea una sesión HTTP.
El usuario es redirigido a home.jsp.
Incluye botón de Cerrar sesión, que invalida la sesión activa.

🧠 Aprendizajes clave del proyecto

Uso correcto de Jakarta EE con Tomcat 10
Manejo de ClassLoader y dependencias JDBC
Separación de responsabilidades (Servlet / DAO / JSP)
Flujo completo de autenticación web
Buenas prácticas con Maven y WAR

🚀 Posibles mejoras futuras
Uso de hash de contraseñas (BCrypt)
Implementación de JNDI DataSource
Filtros para protección de rutas
Manejo de roles y permisos
Integración con Jenkins y CI/CD
Despliegue en servidor productivo

👤 Autor
Rubén Rivera
Proyecto académico – Java Maven WebApp / Ingeniería Informática
