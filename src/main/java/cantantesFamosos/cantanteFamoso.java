package cantantesFamosos;

public class cantanteFamoso {
    
    private String nombre;
    private String discoConMasVentas;
    private int totalVentas;
    
    public cantanteFamoso() {
        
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
