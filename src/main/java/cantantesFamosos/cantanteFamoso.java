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
