# SpringBoot

Exercicio do modulo SpringBoot da EBAC.

## O que foi criado

- Projeto Maven em Java com empacotamento `war`.
- Dependencias: Spring Web, Spring Data JPA, Lombok, Actuator, DevTools e PostgreSQL.
- Entidade `Cliente`, repositorio `ClienteRepository` e endpoint `GET /clientes`.
- Carga inicial com `CommandLineRunner`, como demonstrado na aula.
- Actuator exposto em `/actuator`.

## Como executar

O projeto esta configurado com H2 em memoria para subir localmente sem exigir PostgreSQL:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

Depois de subir a aplicacao:

- `http://localhost:8080/clientes`
- `http://localhost:8080/actuator`
- `http://localhost:8080/actuator/health`

## PostgreSQL

A dependencia do PostgreSQL esta no `pom.xml`, conforme a aula. Para usar PostgreSQL, troque as propriedades do datasource em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/springboot
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver
```
