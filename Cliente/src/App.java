import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int port = 1099;
        Registry reg = LocateRegistry.getRegistry("localhost", port);
        ReservaInterface reservaService = (ReservaInterface) reg.lookup("reservaService");

        while(true){
            System.out.println("Digite o número da operação desejada:\nInserir Reserva  - 1\nDeletar Reverva  - 2"+
            "\nListar Revervar  - 3\nProcurar Reverva - 4\nSair do sistema  - 5");
            
            int operacao = sc.nextInt();
            //Inserir reserva
            if(operacao == 1){
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

                System.out.println("Id da reserva: ");
                int reservaId = sc.nextInt();
                System.out.println("Id do espaço: ");
                int espacoId = sc.nextInt();
                System.out.println("Id do usuário: ");
                int userId = sc.nextInt();
                System.out.println("Data e horário de início: ");
                sc.nextLine(); // Resolve problema de pular o input
                LocalDateTime inicio = LocalDateTime.parse(sc.nextLine().trim(), formatter);
                System.out.println("Data e horário do fim: ");
                LocalDateTime fim = LocalDateTime.parse(sc.nextLine().trim(), formatter);

                Reserva reserva = new Reserva(reservaId, espacoId, userId, inicio, fim);

                if(reservaService.inserirReserva(reserva)){
                    System.out.println("Reserva inserida com sucesso!");
                }
                
                else
                    System.out.println("Erro ao inserir reserva");
            }
            //Deletar reserva
            else if(operacao == 2){
                System.out.println("Id da reserva: ");
                int reservaId = sc.nextInt();

                if(reservaService.deletarReserva(reservaId)){
                    System.out.println("Reserva deletada com sucesso!");
                }

                else
                    System.out.println("Erro ao deletar reserva");
            }
            //Listar reserva
            else if(operacao == 3){
                List<Reserva> reservas = reservaService.listarReservas();

                for (Reserva r : reservas){
                    System.out.println("Id: " + r.getId() + " | Inicio: " + r.getInicio() + " | Fim: " + r.getFim());
                }
            }
            //Procurar reserva
            else if(operacao == 4){
                System.out.println("Id da reserva: ");
                int reservaId = sc.nextInt();

                Reserva reserva = reservaService.procurarReserva(reservaId);
                System.out.println("Id: " + reserva.getId() + " | Inicio: " + reserva.getInicio() + " | Fim: " + reserva.getFim());
            }
            //Sair do sistema
            else if(operacao == 5){
                break;
            }
            
            else{
                System.out.println("Operação Inválida");
            }
        }

        sc.close();
    }
}
