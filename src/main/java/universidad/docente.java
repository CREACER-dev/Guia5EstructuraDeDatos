package universidad;

public class docente extends persona {

    private String area;

    public docente(int id, String nombres, String apellidos, String direccion, String telefono, String area) {
        super(id, nombres, apellidos, direccion, telefono);
        this.area = area;

    }

    @Override
    public String tipoPersona() {
        return "Docente";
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
