public class Laboratorio extends EspacoFisico {
    private String tipoEquipamento;

    public Laboratorio(int id, String nome, int capacidade, int campusId, String tipoEquipamento) {
        super(id, nome, capacidade, campusId);
        this.tipoEquipamento = tipoEquipamento; //TI, Química, Artes
    }

    public String getTipoEquipamento() { return tipoEquipamento; }
    public void setTipoEquipamento(String tipoEquipamento) { this.tipoEquipamento = tipoEquipamento; }
}