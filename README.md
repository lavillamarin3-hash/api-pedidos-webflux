# API reactiva de pedidos

Taller individual 2.1 – Programacion Avanzada, ESPE (NRC 36759).

API REST desarrollada con Java 17, Spring Boot 3.5.0 y Spring WebFlux. Datos de ejemplo en memoria, sin base de datos. Se aplican interfaces funcionales, Streams API, Mono, Flux y pruebas con JUnit 5, StepVerifier y WebTestClient.

## Requisitos
- JDK 17 o 21
- Apache Maven 3.6.3 o superior
- IntelliJ IDEA (opcional)

## Ejecutar
Desde la raiz:
```bash
mvn clean test
mvn spring-boot:run
```

## Endpoints

| Metodo | Ruta | Respuesta |
| --- | --- | --- |
| GET | /api/pedidos | 200, seis pedidos |
| GET | /api/pedidos/aprobados | 200, pedidos 1, 2 y 3 |
| GET | /api/pedidos/1 | 200, pedido 1 |
| GET | /api/pedidos/999 | 404 |
| GET | /api/pedidos/eventos | 200, seis eventos SSE con intervalo de un segundo |

Ejemplos en otra terminal:
```bash
curl -i http://localhost:8080/api/pedidos
curl -i http://localhost:8080/api/pedidos/aprobados
curl -i http://localhost:8080/api/pedidos/1
curl -i http://localhost:8080/api/pedidos/999
curl -N -i http://localhost:8080/api/pedidos/eventos
```

En Windows PowerShell usar `curl.exe` en lugar de `curl`.

## Diseno
- model/Pedido.java: modelo inmutable.
- service/PedidoService.java: datos, Predicate, Function, Consumer, Supplier, Streams y flujos reactivos.
- controller/PedidoController.java: endpoints HTTP, error 404 y SSE.

## Pruebas
Cuatro pruebas unitarias del servicio (AAA) y dos pruebas de integracion HTTP mediante WebTestClient. Para ejecutarlas: `mvn clean test`.
Los resultados se registran en `target/surefire-reports/`.

## Datos
La lista de seis pedidos incluye Ana y Carlos repetidos, cuatro aprobados, un pedido de $100 y un aprobado menor de $100. Solo los IDs 1, 2 y 3 cumplen ambos requisitos del filtro. Los clientes resultantes son ANA y CARLOS.
