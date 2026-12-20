package ec.edu.espe.pedidos.controller;

import ec.edu.espe.pedidos.model.Pedido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class PedidoControllerTest {

    @LocalServerPort
    private int puerto;

    private WebTestClient cliente;

    @BeforeEach
    void configurarCliente() {
        cliente = WebTestClient.bindToServer()
                .baseUrl("http://localhost:" + puerto)
                .build();
    }

    @Test
    void pedidosAprobadosRetorna200() {

        cliente.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Pedido.class)
                .hasSize(3)
                .value(pedidos -> assertTrue(
                        pedidos.stream().allMatch(
                                p -> "APROBADO".equals(p.estado())
                                        && p.total() >= 100
                        )
                ));
    }

    @Test
    void pedidoInexistenteRetorna404() {

        cliente.get()
                .uri("/api/pedidos/999")
                .exchange()
                .expectStatus().isNotFound();
    }
}