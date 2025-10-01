package universidad;

import common.solicitar;
import javax.swing.JPanel;

public class PersonaBuilder {

    JPanel jPanel1;

    private int id;
    private String tipo;
    private String nombres;
    private String apellidos;
    private String direccion;
    private String telefono;
    private String atributo;

    public PersonaBuilder(JPanel jPanel1) {
        this.jPanel1 = jPanel1;
        //id = Integer.MIN_VALUE;
        //tipo = "";
        //nombres = "";
        //apellidos = "";
        //direccion = "";
        //telefono = "";
        //atributo = "";
    }

    public PersonaBuilder solicitarTipo() {
        tipo = solicitar.datoOption(jPanel1, "Seleccione el tipo:", new String[]{"Administrativo", "Docente", "Estudiante"});
        System.out.println("Tipo: " + tipo);
        return this;
    }

    public PersonaBuilder solicitarId() {
        if (tipo != null) {
            String mensaje = "Ingrese el documento del " + tipo.toLowerCase();
            id = solicitar.datoInteger(jPanel1, mensaje, "Documento de identidad");
        }
        return this;
    }

    public PersonaBuilder solicitarNombres() {
        if (id != Integer.MIN_VALUE && tipo != null) {
            String mensaje = "Ingrese los nombres del " + tipo.toLowerCase();
            nombres = solicitar.datoString(jPanel1, mensaje, "Nombres " + tipo.toLowerCase());
        }
        return this;
    }

    public PersonaBuilder solicitarApellidos() {
        if (nombres != null) {
            String mensaje = "Ingrese los apellidos del " + tipo.toLowerCase();
            apellidos = solicitar.datoString(jPanel1, mensaje, "Apellidos " + tipo.toLowerCase());
        }
        return this;
    }

    public PersonaBuilder solicitarDireccion() {
        if (apellidos != null) {
            String mensaje = "Ingrese la dirección de " + nombres.toUpperCase();
            direccion = solicitar.datoString(jPanel1, mensaje, "Direccion");
        }
        return this;
    }

    public PersonaBuilder solicitarTelefono() {
        if (direccion != null) {
            String mensaje = "Ingrese el telefono de " + nombres.toUpperCase();
            telefono = solicitar.datoString(jPanel1, mensaje, "Telefono");
        }
        return this;
    }

    public PersonaBuilder solicitarAtributo() {
        if (telefono != null) {
            String mensaje = "Ingrese " + (tipo.equals("Docente") || tipo.equals("Administrativo") ? "el área del " : "la carrera del ") + tipo.toLowerCase() + " " + nombres.toUpperCase();
            atributo = solicitar.datoString(jPanel1, mensaje, tipo);
        }
        return this;
    }

    public persona build() {
        if (atributo == null || atributo.isEmpty()) {
            return null;
        }
        return switch (tipo.toLowerCase()) {
            case "estudiante" -> new estudiante(id, nombres, apellidos, direccion, telefono, atributo);
            case "docente" -> new docente(id, nombres, apellidos, direccion, telefono, atributo);
            case "administrativo" -> new administrativo(id, nombres, apellidos, direccion, telefono, atributo);
            default -> null;
        };
    }
}
