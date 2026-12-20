package ec.edu.espe.pedidos.service;

import ec.edu.espe.pedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    @Test
    void filtraPedidosAprobadosMayorIgual100() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        Flux<Pedido> resultado = service.listarAprobados();

        // Assert
        StepVerifier.create(resultado.map(Pedido::id))
                .expectNext(1L, 2L, 3L)
                .verifyComplete();
    }

    @Test
    void excluyePedidosPendientes() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        Flux<Pedido> resultado = service.listarAprobados();

        // Assert
        StepVerifier.create(resultado.collectList())
                .assertNext(pedidos -> {
                    assertFalse(pedidos.isEmpty());

                    assertTrue(pedidos.stream()
                            .allMatch(p -> "APROBADO".equals(p.estado())));

                    assertFalse(pedidos.stream()
                            .anyMatch(p -> p.id().equals(5L)));
                })
                .verifyComplete();
    }

    @Test
    void ordenaClientesYEliminaDuplicados() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        List<String> resultado = service.clientesAprobados();

        // Assert
        assertEquals(List.of("ANA", "CARLOS"), resultado);
    }

    @Test
    void consultaPedidoInexistente() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        Mono<Pedido> resultado = service.buscarPorId(999L);

        // Assert
        StepVerifier.create(resultado)
                .verifyComplete();
    }
}