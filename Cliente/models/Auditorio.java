public class Auditorio extends EspacoFisico {
    private boolean temPalco;

    public Auditorio(int id, String nome, int capacidade, int campusId, boolean temPalco) {
        super(id, nome, capacidade, campusId);
        this.temPalco = temPalco;
    }

    public boolean isTemPalco() { return temPalco; }
    public void setTemPalco(boolean temPalco) { this.temPalco = temPalco; }
}