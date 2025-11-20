import java.rmi.*;
import java.util.List;

public interface ReservaInterface extends Remote{
    boolean inserirReserva(Reserva reserva) throws RemoteException;
    boolean deletarReserva(int id) throws RemoteException;
    List<Reserva> listarReservas() throws RemoteException;
    Reserva procurarReserva(int id) throws RemoteException;
}