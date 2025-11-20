import java.io.Serializable;
import java.time.LocalDateTime;

public class Reserva implements Serializable{
    private int id;
    private int espacoId;
    private int usuarioId;
    private LocalDateTime inicio;
    private LocalDateTime fim;

    public Reserva(int id, int espacoId, int usuarioId, LocalDateTime inicio, LocalDateTime fim) {
        this.id = id;
        this.espacoId = espacoId;
        this.usuarioId = usuarioId;
        this.inicio = inicio;
        this.fim = fim;
    }

    public int getId() { return id; }
    public int getEspacoId() { return espacoId; }
    public int getUsuarioId() { return usuarioId; }
    public LocalDateTime getInicio() { return inicio; }
    public LocalDateTime getFim() { return fim; }

    public void setId(int id) { this.id = id; }
    public void setEspacoId(int espacoId) { this.espacoId = espacoId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }
    public void setFim(LocalDateTime fim) { this.fim = fim; }
}