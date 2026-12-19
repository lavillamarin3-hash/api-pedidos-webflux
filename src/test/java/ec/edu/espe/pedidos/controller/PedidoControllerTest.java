package ec.edu.espe.pedidos.controller;

import ec.edu.espe.pedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PedidoControllerTest {

    @Autowired
    private WebTestClient cliente;

    @Test
    void aprobadosResponde200YDatosFiltrados() {
        cliente.get().uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Pedido.class)
                .hasSize(3)
                .value(pedidos -> assertTrue(pedidos.stream().allMatch(
                        p -> "APROBADO".equals(p.estado()) && p.total() >= 100)));
    }

    @Test
    void idInexistenteResponde404() {
        cliente.get().uri("/api/pedidos/999")
                .exchange()
                .expectStatus().isNotFound();
    }
}