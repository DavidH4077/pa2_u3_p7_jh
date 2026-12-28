package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.EscuderiaService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PilotoService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Escuderia;
import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.model.Piloto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private EscuderiaService escuderiaService;
    @Inject
    private PilotoService pilotoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Escuderia eq1 = new Escuderia();
        eq1.setNombre("Oracle Red Bull Racing");
        eq1.setPais("Austria");

        Piloto p1 = new Piloto();
        p1.setNombre("Max Verstappen");
        p1.setNumero(1);
        p1.setEscuderia(eq1);

        Piloto p2 = new Piloto();
        p2.setNombre("Liam Lawson");
        p2.setNumero(30);
        p2.setEscuderia(eq1);

        Piloto p3 = new Piloto();
        p3.setNombre("Yuki Tsunoda");
        p3.setNumero(22);
        p3.setEscuderia(eq1);

        eq1.setPilotos(List.of(p1, p2, p3));

        // this.escuderiaService.insertar(eq1);
        Escuderia equipoEncontrado = this.escuderiaService.buscarPorId(1);
        System.out.println(equipoEncontrado);

        for (Piloto p : equipoEncontrado.getPilotos()) {
            System.out.println(p);
        }

        return 0;
    }

}
