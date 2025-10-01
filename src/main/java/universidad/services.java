package universidad;

import java.lang.reflect.Method;
import java.util.HashMap;

public class services {
    
    private services() {
        throw new UnsupportedOperationException("Esta clase es utilitaria, no se puede instanciar");
    }
    
    /**
     * Método encargado de buscar el valor más grande de un atributo de clase
     *
     * @param lista Se carga la lista para recorrerla
     * @param metodo Agregar el nombre exacto del método de la clase (getNombre,
     * getDiscoMasVentas, getTotalVentas)
     * @return Retorna un número entero
     */
    public static int mayorTamanio(HashMap<Integer, persona> lista, String metodo) {
        int temp = Integer.MIN_VALUE;
        try {
            for (int id : lista.keySet()) {
                persona Persona = lista.get(id);
                Method getter = Persona.getClass().getSuperclass().getDeclaredMethod(metodo);
                Object valor = getter.invoke(Persona);
                if (valor instanceof String && ((String) valor).length() > temp) {
                    temp = ((String) valor).length();
                } else if (valor instanceof Integer && String.valueOf(valor).length() > temp) {
                    temp = String.valueOf(valor).length();
                }
            }
        } catch (java.lang.NoSuchMethodException ex) {
            System.out.println(ex + " - No existe el método " + metodo + " en la clase persona");
        } catch (java.lang.IllegalAccessException ex) {
            System.out.println("Error: " + ex);
        } catch (java.lang.reflect.InvocationTargetException ex) {
            System.out.println("Error: " + ex);
        }
        return temp;
    }
    
    /**
     * Método encargado de crear una barra separadora
     * 
     * @param tam Se especifica la longitud de la barra
     * @param character La barra será construida con el caracter agregado
     * @return Retorna la barra construida (String)
     */
    public static String separador(int tam, char character) {
        StringBuilder temp = new StringBuilder();
        for (int i = 0; i < tam; i++) {
            temp.append(character);
        }
        return temp.toString();
    }
}
