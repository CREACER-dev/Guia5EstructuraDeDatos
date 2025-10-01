package cantantesFamosos;

public class cantanteFamoso {

    private String nombre;
    private String discoConMasVentas;
    private int totalVentas;

    public cantanteFamoso(String nombre, String discoConMasVentas, int totalVentas) {
        this.nombre = nombre;
        this.discoConMasVentas = discoConMasVentas;
        this.totalVentas = totalVentas;
    }

    /**
     * Método constructor encargado de hacer copia de objetos
     * 
     * @param temp Agregue el objeto tipo "cantanteFamoso", para realizar una copia exacta
     */
    public cantanteFamoso(cantanteFamoso temp) {
        this.nombre = temp.nombre;
        this.discoConMasVentas = temp.discoConMasVentas;
        this.totalVentas = temp.totalVentas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDiscoMasVentas() {
        return discoConMasVentas;
    }

    public void setDiscoMasVentas(String discoConMasVentas) {
        this.discoConMasVentas = discoConMasVentas;
    }

    public int getTotalVentas() {
        return totalVentas;
    }

    public void setTotalVentas(int totalVentas) {
        this.totalVentas = totalVentas;
    }
}
