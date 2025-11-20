public abstract class EspacoFisico {
    protected int id;
    protected String nome;
    protected int capacidade;
    protected int campusId;

    public EspacoFisico(int id, String nome, int capacidade, int campusId) {
        this.id = id;
        this.nome = nome;
        this.capacidade = capacidade;
        this.campusId = campusId;
    }
    
    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getCapacidade() { return capacidade; }
    public int getCampusId() { return campusId; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }
    public void setCampusId(int campusId) { this.campusId = campusId; }
}