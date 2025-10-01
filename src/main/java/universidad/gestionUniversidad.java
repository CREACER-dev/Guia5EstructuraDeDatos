package universidad;

import common.*;
import java.util.HashMap;
import javax.swing.JPanel;

public class gestionUniversidad {

    private HashMap<Integer, persona> personal;

    public gestionUniversidad() {
        personal = new HashMap<>();
    }

    public void setPersonal(JPanel jPanel1) {
        while (true) {
            persona temp = new PersonaBuilder(jPanel1)
                    .solicitarTipo()
                    .solicitarId()
                    .solicitarNombres()
                    .solicitarApellidos()
                    .solicitarDireccion()
                    .solicitarTelefono()
                    .solicitarAtributo()
                    .build();
            if (temp == null) {
                break;
            }
            personal.put(temp.getId(), temp);
            mostrar.informacion(jPanel1, "Se ha creado el " + temp.getClass());
        }
    }

    public String imprimir() {
        StringBuilder temp = new StringBuilder();
        if (!personal.isEmpty()) {
            int tamId = calculoTam("id", "getId");
            int tamNombres = calculoTam("nombres", "getNombres");
            int tamApellidos = calculoTam("apellidos", "getApellidos");
            int tamDireccion = calculoTam("direccion", "getDireccion");
            int tamTelefono = calculoTam("telefono", "getTelefono");
            int tamAtributo = calculoTam("atributo", "getAtributo");
            int total = tamId + tamNombres + tamApellidos + tamDireccion + tamTelefono + tamAtributo + 36;
            temp.append(services.separador(total, '-')).append("\n");
            temp.append(String.format(
                    "| %-" + tamId + "s | %-14s | %-" + tamNombres + "s | %-" + tamApellidos + "s | %-" + tamDireccion + "s | %-" + tamTelefono + "s | %-" + tamAtributo + "s |\n",
                    "ID", "Tipo", "Nombres", "Apellidos", "Direccion", "Telefono", "Atributo")
            );
            temp.append(services.separador(total, '-')).append("\n");
            for (int ID : personal.keySet()) {
                persona Persona = personal.get(ID);
                temp.append(String.format(
                        "| %-" + tamId + "s | %-14s | %-" + tamNombres + "s | %-" + tamApellidos + "s | %-" + tamDireccion + "s | %-" + tamTelefono + "s | %-" + tamAtributo + "s |\n",
                        ID, Persona.tipoPersona(), Persona.getNombres(), Persona.getApellidos(), Persona.getDireccion(), Persona.getTelefono(), Persona.getAtributo())
                );
            }
            temp.append(services.separador(total, '-')).append("\n");
        } else {
            temp.append("La lista de personal universitario está\nvacía...");
        }
        return temp.toString();
    }

    private int calculoTam(String var, String metodo) {
        int cantidad = var.length();
        int temp = services.mayorTamanio(personal, metodo);
        if (temp > cantidad) {
            return temp;
        } else {
            return cantidad;
        }
    }
}
