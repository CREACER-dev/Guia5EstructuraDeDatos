package universidad;

public class estudiante extends persona{
    
    private String carrera;
    
    public estudiante(int id, String nombres, String apellidos, String direccion, String telefono, String carrera) {
        super(id, nombres, apellidos, direccion, telefono);
        this.carrera = carrera;
    }

    @Override
    public String tipoPersona() {
        return "Estudiante";
    }
    
    @Override
    public String getAtributo() {
        return carrera;
    }

    @Override
    public void setAtributo(String carrera) {
        this.carrera = carrera;
    }
}
