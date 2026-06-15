GESCON_ARF

Proyecto desarrollado con Spring Boot orientado a la gestión de vehículos mediante una API REST conectada a MySQL.

Tecnologías utilizadas
Java 17
Spring Boot 3.5.14
Spring Data JPA
Hibernate
MySQL 8
Docker
Docker Compose
Maven
JUnit 5
Git
GitHub Actions
AWS EC2
Funcionalidades

La aplicación permite:

Consultar vehículos almacenados.
Buscar vehículos por marca.
Insertar nuevos vehículos.
Persistir datos en MySQL.
Ejecutar la aplicación mediante contenedores Docker.
Estructura del proyecto
src
├── main
│
├── java
│ └── es.iesvdlp.gescon_arf
│
│ ├── controller
│ ├── service
│ ├── repository
│ └── model
│
└── resources
Ejecución local

Clonar repositorio:

git clone https://github.com/Chorru/gescon_arf.git

Entrar al proyecto:

cd gescon_arf

Levantar contenedores:

docker compose up -d

Acceder a la API:

http://localhost:8082/coches
Integración continua (CI/CD)

Se ha configurado un flujo automático mediante GitHub Actions encargado de:

Compilar el proyecto.
Ejecutar pruebas JUnit.
Construir imagen Docker.
Publicar imagen en Docker Hub.
Imagen Docker

Repositorio Docker Hub:

alejandro4/gescon_arf

Descarga:

docker pull alejandro4/gescon_arf:latest
Despliegue Cloud (AWS EC2)

La aplicación fue desplegada en una instancia EC2 Ubuntu utilizando Docker Compose.

Endpoint de validación:

http://13.49.223.193:8082/coches
API REST
Obtener vehículos

GET

/coches

Ejemplo:

/coches?marca=Seat
Crear vehículo

POST

{
  "identificador": 9,
  "marca": "Honda",
  "modelo": "Civic",
  "cilindrada": 1600
}
Autor

Alejandro RodriguezGESCON_ARF – Sistema de Gestión de Concesionario
Descripción

GESCON_ARF es una aplicación desarrollada con Spring Boot que permite gestionar vehículos almacenados en una base de datos MySQL mediante una API REST.

La aplicación permite:

Consultar coches por marca.
Crear nuevos coches.
Persistir datos usando JPA/Hibernate.
Ejecutarse mediante Docker y Docker Compose.
Validar funcionamiento mediante pruebas JUnit.
Tecnologías utilizadas
Java 17
Spring Boot 3.5.14
Spring Data JPA
Hibernate
MySQL 8
Docker
Docker Compose
Maven
JUnit 5
Git
GitHub
Requisitos

Instalar previamente:

Java JDK 17
Eclipse IDE
Docker Desktop
Git
Clonar el proyecto
git clone https://github.com/Chorru/gescon_arf.git

Entrar al proyecto:

cd gescon_arf
Compilar el proyecto

Desde Eclipse:

Run As → Maven build...

Goals:

clean package

Se generará:

target/gescon_arf-0.0.1-SNAPSHOT.jar
Ejecución con Docker Compose

Situarse en la carpeta del proyecto:

docker compose up -d

Comprobar contenedores:

docker ps

Deben aparecer:

api_concesionario
concesionario_arf
Acceso a la aplicación

Consultar coches por marca:

http://localhost:8082/coches?marca=Seat

Ejemplo de respuesta:

[
 {
   "identificador":2,
   "marca":"Seat",
   "modelo":"Leon",
   "cilindrada":1600
 }
]
Crear un coche (POST)

URL:

http://localhost:8082/coches

Body JSON:

{
 "identificador":8,
 "marca":"Toyota",
 "modelo":"Corolla",
 "cilindrada":1800
}
Ejecutar pruebas

Desde Eclipse:

Run As → JUnit Test

Pruebas implementadas:

Consulta por marca existente.
Consulta por marca inexistente.
Validación de cilindrada nula.
Validación de cilindrada cero.
Creación correcta de coche.
Estructura del proyecto
src
├── main
│   ├── java
│   │   └── es.iesvdlp.gescon_arf
│   │       ├── controller
│   │       ├── model
│   │       ├── repository
│   │       └── service
│   └── resources

└── test
    └── java
Autor

Alejandro Rodriguez

Repositorio:

https://github.com/Chorru/gescon_arf