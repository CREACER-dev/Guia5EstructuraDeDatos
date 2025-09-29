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
    
    public String getNombre() {
        return nombre;
    }
    
    public String getDiscoMasVentas() {
        return discoConMasVentas;
    }
    
    public int getTotalVentas() {
        return totalVentas;
    }
}
