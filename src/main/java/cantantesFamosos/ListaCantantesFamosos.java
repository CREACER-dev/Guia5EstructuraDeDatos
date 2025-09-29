package cantantesFamosos;

import common.mostrar;
import common.solicitar;
import java.util.ArrayList;
import javax.swing.JPanel;

public class ListaCantantesFamosos {

    ArrayList<cantanteFamoso> listaCantantesFamosos;

    public ListaCantantesFamosos() {
        listaCantantesFamosos = new ArrayList<>();
    }

    public ArrayList<cantanteFamoso> getListaCantantesFamosos() {
        return listaCantantesFamosos;
    }

    public void setCantanteFamoso(JPanel jPanel1) {
        String nombreCantante = "";
        String nombreDisco = "";
        int ventas = -1;
        while (true) {
            nombreCantante = solicitar.datoString(jPanel1, "Ingrese el nombre del cantante", "Nombre cantante");
            if (nombreCantante != null && !nombreCantante.isEmpty()) {
                nombreDisco = solicitar.datoString(jPanel1, "Ingrese el nombre del disco", "Nombre Disco");
                if (nombreDisco != null && !nombreDisco.isEmpty()) {
                    ventas = solicitar.datoInteger(jPanel1, "Ingrese la cantidad de ventas del\ndisco " + nombreDisco, "Cantidad de ventas " + nombreDisco);
                    if (ventas != Integer.MIN_VALUE) {
                        listaCantantesFamosos.add(new cantanteFamoso(nombreCantante, nombreDisco, ventas));
                        mostrar.informacion(jPanel1, "Cantante creado exitosamente.");
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
    }

    public String imprimir() {
        StringBuilder temp = new StringBuilder();
        if (!listaCantantesFamosos.isEmpty()) {
            int tamNombre = (
                    services.mayorTamanio(listaCantantesFamosos, "getNombre") < 7
                    ? 7
                    : services.mayorTamanio(listaCantantesFamosos, "getNombre")
                    );
            int tamDisco = (services.mayorTamanio(listaCantantesFamosos, "getDiscoMasVentas") < 12
                    ? 12
                    : services.mayorTamanio(listaCantantesFamosos, "getDiscoMasVentas")
                    );
            int tamCantidad = (
                    services.mayorTamanio(listaCantantesFamosos, "getTotalVentas") < 6
                    ? 6
                    : services.mayorTamanio(listaCantantesFamosos, "getTotalVentas")
                    );
            temp.append(String.format(
                    "| %-"+ tamNombre +"s | %-" + tamDisco + "s | %-" + tamCantidad + "s |\n",
                    "Nombres", "Nombre disco", "Ventas")
            );
            for (cantanteFamoso cantante : listaCantantesFamosos) {
                temp.append(String.format(
                        "| %-" + tamNombre + "s | %-" + tamDisco + "s | %-" + tamCantidad + "s |\n",
                        cantante.getNombre(), cantante.getDiscoMasVentas(), cantante.getTotalVentas())
                );
            }
        } else {
            temp.append("La lista de cantantes está vacía...");
        }
        return temp.toString();
    }
}
