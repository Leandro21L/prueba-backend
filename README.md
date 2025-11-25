# 🏦 Sistema de Cajero Automático - Backend

Sistema backend desarrollado con **Spring Boot 3** y **MySQL** para gestionar operaciones de cajero automático.

## 📋 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

- **Java 17 o superior** - [Descargar aquí](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6+** - [Descargar aquí](https://maven.apache.org/download.cgi)
- **MySQL 8.0+** - [Descargar aquí](https://dev.mysql.com/downloads/mysql/)

### Verificar instalaciones

```bash
java -version
mvn -version
mysql --version
```

## 🗄️ Configuración de Base de Datos

### 1. Crear la base de datos

Conectarse a MySQL:

```bash
mysql -u root -p
```

Ejecutar los siguientes comandos:

```sql
CREATE DATABASE prueba_tecnica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER 'prueba'@'localhost' IDENTIFIED BY 'pass';
GRANT ALL PRIVILEGES ON atm_db.* TO 'prueba'@'localhost';
FLUSH PRIVILEGES;

EXIT;
```

### 2. Crear las tablas e insertar datos iniciales

Ejecutar el siguiente script SQL:

```sql
USE prueba_tecnica;

-- Tabla de usuarios
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    name VARCHAR(100) NOT NULL,
    balance DOUBLE NOT NULL DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla de intentos de retiro
CREATE TABLE withdrawal_attempts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    date DATETIME NOT NULL,
    amount DOUBLE NOT NULL,
    status VARCHAR(50) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_date (date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Datos iniciales
INSERT INTO users (username, password, name, balance) VALUES 
('usuario1', 'pass123', 'Juan Pérez', 5000000),
('usuario2', 'pass456', 'María García', 3000000),
('usuario3', 'pass789', 'Carlos López', 1000000);
```

## ⚙️ Configuración del Proyecto

### 1. Configurar application.properties

Editar el archivo `src/main/resources/application.properties`:

```properties
# MySQL Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/prueba_tecnica?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=prueba
spring.datasource.password=pass
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Server
server.port=8080
```

**Nota:** Si usas el usuario `root` de MySQL, cambia:
```properties
spring.datasource.username=root
spring.datasource.password=tu_password_de_root
```

## 🚀 Instalación y Ejecución

### Opción 1: Usando Maven (Recomendado)

```bash
# 1. Navegar al directorio del proyecto
cd atm-backend

# 2. Limpiar y compilar el proyecto
mvn clean install

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

### Opción 2: Usando el JAR generado

```bash
# 1. Compilar el proyecto
mvn clean package

# 2. Ejecutar el JAR
java -jar target/atm-backend-1.0.0.jar
```

### Verificar que el servidor está corriendo

Deberías ver en la consola:

```
Started PruebaTecnicaApplication in X.XXX seconds
```

El servidor estará disponible en: **http://localhost:8080**

## 📡 Endpoints de la API

### Autenticación

**POST** `/api/auth/login`
```json
{
  "username": "usuario1",
  "password": "pass123"
}
```

### Retiro

**POST** `/api/withdraw`
```json
{
  "userId": 1,
  "amount": 136000
}
```

### Reporte

**GET** `/api/report`

## 👥 Usuarios de Prueba

| Usuario | Contraseña | Nombre | Saldo Inicial |
|---------|-----------|---------|---------------|
| usuario1 | pass123 | Juan Pérez | $5,000,000 |
| usuario2 | pass456 | María García | $3,000,000 |
| usuario3 | pass789 | Carlos López | $1,000,000 |

## 🧪 Pruebas con cURL

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"usuario1","password":"pass123"}'
```

### Retiro
```bash
curl -X POST http://localhost:8080/api/withdraw \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"amount":136000}'
```

### Reporte
```bash
curl http://localhost:8080/api/report
```

## 📦 Estructura del Proyecto

```
src/main/java/co/edu/uptc/pruebatecnica/
├── PruebaTecnicaApplication.java
├── controller/
│   ├── AuthController.java
│   ├── ReportController.java
│   └── WithdrawalController.java
├── model/
│   ├── User.java
│   ├── WithdrawalAttempt.java
│   └── WithdrawalReport.java
├── repository/
│   ├── UserRepository.java
│   └── WithdrawalAttemptRepository.java
├── service/
│   ├── AuthService.java
│   ├── ReportService.java
│   └── WithdrawalService.java
└── dto/
    ├── LoginRequest.java
    ├── WithdrawalRequest.java
    └── WithdrawalResponse.java
```

## 🛠️ Tecnologías Utilizadas

- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Hibernate**
- **MySQL 8.0**
- **Lombok**
- **Maven**

## ❗ Solución de Problemas

### Error: "Access denied for user"
- Verifica las credenciales en `application.properties`
- Asegúrate de que el usuario MySQL tenga permisos

### Error: "Table 'atm_db.users' doesn't exist"
- Ejecuta el script SQL de creación de tablas
- Verifica que `spring.jpa.hibernate.ddl-auto=update`

### Puerto 8080 ya en uso
```bash
# Cambiar el puerto en application.properties
server.port=8081
```

### La aplicación no compila
```bash
mvn clean install -U
```

## 📝 Notas Adicionales

- El sistema usa **Hibernate** como ORM
- Las consultas de reporte usan **SQL nativo** para mejor rendimiento
- Los retiros se registran en la tabla `withdrawal_attempts` con estado:
  - `RETIRO_EXITOSO` - Cuando el retiro fue exitoso
  - `FONDOS_INSUFICIENTES` - Cuando no hay suficiente saldo
- El algoritmo de billetes usa denominaciones: 50.000, 20.000, 10.000, 5.000, 2.000, 1.000

## 📞 Soporte

Si encuentras algún problema durante la instalación o ejecución, verifica:

1. ✅ Java 17+ instalado
2. ✅ MySQL corriendo (`systemctl status mysql` o `brew services list`)
3. ✅ Base de datos `atm_db` creada
4. ✅ Tablas creadas con el script SQL
5. ✅ Credenciales correctas en `application.properties`
6. ✅ Puerto 8080 disponible

---

**Desarrollado con ❤️ usando Spring Boot**