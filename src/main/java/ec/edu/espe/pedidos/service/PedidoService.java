package ec.edu.espe.pedidos.service;

import ec.edu.espe.pedidos.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Ana", 100.00, "APROBADO"),
            new Pedido(2L, "Carlos", 250.00, "APROBADO"),
            new Pedido(3L, "Ana", 150.00, "APROBADO"),
            new Pedido(4L, "Lucia", 89.99, "APROBADO"),
            new Pedido(5L, "Carlos", 180.00, "PENDIENTE"),
            new Pedido(6L, "Pedro", 60.00, "PENDIENTE")
    );

    // Interfaces funcionales y expresiones lambda

    private final Predicate<Pedido> aprobadoMinimo =
            p -> "APROBADO".equals(p.estado()) && p.total() >= 100;

    private final Function<Pedido, String> clienteMayusculas =
            p -> p.cliente().toUpperCase(Locale.ROOT);

    private final Consumer<Pedido> mostrarResumen =
            p -> System.out.println(p.cliente() + " - $" + p.total());

    private final Supplier<String> mensajeEstado =
            () -> "Servicio de pedidos disponible";

    public PedidoService() {
        System.out.println(mensajeEstado.get());
        pedidos.forEach(mostrarResumen);
    }

    // Streams API

    public List<String> clientesAprobados() {
        return pedidos.stream()
                .filter(aprobadoMinimo)
                .map(clienteMayusculas)
                .distinct()
                .sorted()
                .toList();
    }

    // Programación reactiva: Flux

    public Flux<Pedido> listarPedidos() {
        return Flux.fromIterable(pedidos);
    }

    public Flux<Pedido> listarAprobados() {
        return listarPedidos()
                .filter(aprobadoMinimo);
    }

    // Programación reactiva: Mono

    public Mono<Pedido> buscarPorId(Long id) {
        return listarPedidos()
                .filter(p -> p.id().equals(id))
                .next();
    }

    // Eventos reactivos no bloqueantes

    public Flux<Pedido> eventos() {
        return listarPedidos()
                .delayElements(Duration.ofSeconds(1));
    }
}