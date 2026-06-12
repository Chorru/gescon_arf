GESCON_ARF – Sistema de Gestión de Concesionario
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