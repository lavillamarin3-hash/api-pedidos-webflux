package ec.edu.espe.pedidos.service;

import ec.edu.espe.pedidos.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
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

    private final Predicate<Pedido> aprobadoMinimo =
            p -> "APROBADO".equals(p.estado()) && p.total() >= 100;
    private final Function<Pedido, String> clienteMayusculas =
            p -> p.cliente().toUpperCase(Locale.ROOT);
    private final Consumer<Pedido> mostrarResumen =
            p -> System.out.printf("Pedido %d: %s - $%.2f (%s)%n",
                    p.id(), p.cliente(), p.total(), p.estado());
    private final Supplier<String> mensajeEstado =
            () -> "Servicio de pedidos disponible";

    public PedidoService() {
        System.out.println(mensajeEstado.get());
        pedidos.forEach(mostrarResumen);
    }

    // Streams API: se crea una nueva lista sin modificar la original.
    public List<String> clientesAprobados() {
        return pedidos.stream()
                .filter(aprobadoMinimo)
                .map(clienteMayusculas)
                .distinct()
                .sorted()
                .toList();
    }

    public Flux<Pedido> listarPedidos() {
        return Flux.fromIterable(pedidos);
    }

    public Flux<Pedido> listarAprobados() {
        return listarPedidos().filter(aprobadoMinimo);
    }

    public Mono<Pedido> buscarPorId(Long id) {
        return listarPedidos()
                .filter(p -> p.id().equals(id))
                .next();
    }

    public Flux<Pedido> eventos() {
        return listarPedidos().delayElements(Duration.ofSeconds(1));
    }
}