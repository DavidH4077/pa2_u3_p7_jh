package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{
    @Inject
    private  PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    @Inject
    private ClienteService clienteService;
    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }


    @Override
    public int run(String... args) throws Exception {
            
        Cliente cl1=new Cliente();
        cl1.setCedula("0401938022");
        cl1.setNombre("David");

        Pedido p1=new Pedido();
        p1.setNumero("PD-001");
        p1.setFecha(LocalDate.now());
        p1.setCliente(cl1);

        Pedido p2=new Pedido();
        p2.setNumero("PD-002");
        p2.setFecha(LocalDate.now());
        p2.setCliente(cl1);

        Pedido p3=new Pedido();
        p3.setNumero("PD-003");
        p3.setFecha(LocalDate.now());
        p3.setCliente(cl1);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(p1);
        pedidos.add(p2);
        pedidos.add(p3);
        cl1.setPedidos(pedidos);

        //this.clienteService.guardar(cl1);

        Cliente cliente = this.clienteService.buscarPorId(cl1.getId());
        System.out.println(cliente);



        

        
        return 0;
    }

}
