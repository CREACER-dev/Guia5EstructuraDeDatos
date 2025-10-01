package universidad;

public class administrativo extends persona {

    private String area;

    public administrativo(int id, String nombres, String apellidos, String direccion, String telefono, String area) {
        super(id, nombres, apellidos, direccion, telefono);
        this.area = area;
    }

    @Override
    public String tipoPersona() {
        return "Administrativo";
    }

    @Override
    public String getAtributo() {
        return area;
    }

    @Override
    public void setAtributo(String area) {
        this.area = area;
    }
}
