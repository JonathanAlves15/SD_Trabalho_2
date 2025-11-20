import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class App {
    public static void main(String[] args) throws Exception {
        int port = 1099;

        ReservaService reservaService = new ReservaService();

        Registry reg = LocateRegistry.createRegistry(port);
        reg.rebind("reservaService", reservaService);

        System.out.println("Servidor rodando na porta: " + port);
    }
}
