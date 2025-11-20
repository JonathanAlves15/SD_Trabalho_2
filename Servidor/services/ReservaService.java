import java.rmi.server.UnicastRemoteObject;
import java.rmi.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaService extends UnicastRemoteObject implements ReservaInterface{
    //Armazenamento temporário
    private List<Reserva> reservas = new ArrayList<>();

    public ReservaService() throws RemoteException {
        this.reservas = new ArrayList<>();
    }

    @Override
    public boolean inserirReserva(Reserva nova) {
        for (Reserva r : reservas) {
            if (r.getEspacoId() == nova.getEspacoId() &&
                !(nova.getFim().isBefore(r.getInicio()) || nova.getInicio().isAfter(r.getFim()))) {
                return false;
            }
        }
        reservas.add(nova);
        return true;
    }

    @Override
    public Reserva procurarReserva(int reservaId) {
        Reserva resultado = null;
        for (Reserva r : reservas) {
            if (r.getId() == reservaId) {
                resultado = r;
            }
        }
        return resultado;
    }

    @Override
    public List<Reserva> listarReservas() {
        return reservas;
    }

    @Override
    public boolean deletarReserva(int reservaId){
        for (int i = 0; i < reservas.size(); i++) {
            Reserva reserva = reservas.get(i);
            
            if (reserva.getId() == reservaId) {
                reservas.remove(i); 
                return true;
            }
        }

        return false;
    }
}