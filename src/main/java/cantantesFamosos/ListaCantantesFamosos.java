package cantantesFamosos;

import common.*;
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
            int tamNombre = (services.mayorTamanio(listaCantantesFamosos, "getNombre") < 7
                    ? 7
                    : services.mayorTamanio(listaCantantesFamosos, "getNombre"));
            int tamDisco = (services.mayorTamanio(listaCantantesFamosos, "getDiscoMasVentas") < 12
                    ? 12
                    : services.mayorTamanio(listaCantantesFamosos, "getDiscoMasVentas"));
            int tamCantidad = (services.mayorTamanio(listaCantantesFamosos, "getTotalVentas") < 6
                    ? 6
                    : services.mayorTamanio(listaCantantesFamosos, "getTotalVentas"));
            int total = tamNombre + tamDisco + tamCantidad + 17;
            int id = 0;
            temp.append(services.separador(total, '-') + "\n");
            temp.append(String.format(
                    "| %-4s | %-" + tamNombre + "s | %-" + tamDisco + "s | %-" + tamCantidad + "s |\n",
                    "ID", "Nombres", "Nombre disco", "Ventas")
            );
            temp.append(services.separador(total, '-') + "\n");
            for (cantanteFamoso cantante : listaCantantesFamosos) {
                temp.append(String.format(
                        "| %-4s | %-" + tamNombre + "s | %-" + tamDisco + "s | %-" + tamCantidad + "s |\n",
                        id, cantante.getNombre(), cantante.getDiscoMasVentas(), cantante.getTotalVentas())
                );
                id++;
            }
            temp.append(services.separador(total, '-') + "\n");
        } else {
            temp.append("La lista de cantantes está vacía...");
        }
        return temp.toString();
    }

    public void modificarCantante(JPanel jPanel1) {
        if (!listaCantantesFamosos.isEmpty()) {
            int id = solicitar.datoInteger(jPanel1, "Ingrese el ID del cantante", "Modificar cantante");
            if (id >= 0 && id < listaCantantesFamosos.size()) {
                String nombreCantante = "";
                String nombreDisco = "";
                int ventas;
                nombreCantante = solicitar.datoString(jPanel1, "Ingrese el nombre del cantante", "Nombre cantante");
                if (nombreCantante != null && !nombreCantante.isEmpty()) {
                    nombreDisco = solicitar.datoString(jPanel1, "Ingrese el nombre del disco", "Nombre Disco");
                    if (nombreDisco != null && !nombreDisco.isEmpty()) {
                        ventas = solicitar.datoInteger(jPanel1, "Ingrese la cantidad de ventas del\ndisco " + nombreDisco, "Cantidad de ventas " + nombreDisco);
                        if (ventas != Integer.MIN_VALUE) {
                            listaCantantesFamosos.get(id).setNombre(nombreCantante);
                            listaCantantesFamosos.get(id).setDiscoMasVentas(nombreDisco);
                            listaCantantesFamosos.get(id).setTotalVentas(ventas);
                            mostrar.informacion(jPanel1, "Cantante modificado exitosamente.");
                        }
                    }
                }
            } else {
                mostrar.error(jPanel1, "No existe el Id en la lista");
            }
        } else {
            mostrar.error(jPanel1, "Lista vacía");
        }
    }

    public void eliminarCantante(JPanel jPanel1) {
        if (!listaCantantesFamosos.isEmpty()) {
            int id = solicitar.datoInteger(jPanel1, "Ingrese el ID del cantante", "Modificar cantante");
            if (id >= 0 && id < listaCantantesFamosos.size()) {
                boolean option = solicitar.confirmacion(jPanel1, "Se eliminará el cantante\n" + listaCantantesFamosos.get(id).getNombre());
                if (option) {
                    listaCantantesFamosos.remove(id);
                }
            } else {
                mostrar.error(jPanel1, "No existe el Id en la lista");
            }
        } else {
            mostrar.error(jPanel1, "Lista vacía");
        }
    }

    public void buscarCantante(JPanel jPanel1) {
        String nombre = solicitar.datoString(jPanel1, "Ingrese el nombre del cantante", "Buscar por nombre");
        for(cantanteFamoso cantante : listaCantantesFamosos) {
            if (cantante.getNombre().equals(nombre)) {
                mostrar.informacion(
                        jPanel1,
                        "Cantante encontrado:\nNombre: " + cantante.getNombre() + "\nDisco: " + cantante.getDiscoMasVentas() + "\nVentas: " + cantante.getTotalVentas());
                return;
            }
        }
        mostrar.alerta(jPanel1, "No existe el cantante " + nombre);
    }
    
    public String menorMayor() {
        ArrayList<cantanteFamoso> temp = new ArrayList<>(ordenar.quickSort(listaCantantesFamosos, false));
        listaCantantesFamosos.clear();
        listaCantantesFamosos.addAll(temp);
        return imprimir();
    }
    
    public String mayorMenor() {
        ArrayList<cantanteFamoso> temp = new ArrayList<>(ordenar.quickSort(listaCantantesFamosos, true));
        listaCantantesFamosos.clear();
        listaCantantesFamosos.addAll(temp);
        return imprimir();
    }
}
