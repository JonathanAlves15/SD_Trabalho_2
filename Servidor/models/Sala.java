public class Sala extends EspacoFisico {
    private boolean temProjetor;

    public Sala(int id, String nome, int capacidade, int campusId, boolean temProjetor) {
        super(id, nome, capacidade, campusId);
        this.temProjetor = temProjetor;
    }

    public boolean isTemProjetor() { return temProjetor; }
    public void setTemProjetor(boolean temProjetor) { this.temProjetor = temProjetor; }
}