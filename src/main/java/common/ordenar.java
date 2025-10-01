package common;

import java.util.ArrayList;
import cantantesFamosos.*;

public class ordenar {

    /**
     * 🔹 Método Quick Sort de ordenamiento
     *
     * @param list Recibe una lista de objetos "cantanteFamoso"
     * @param tipo true -> Ordenar de mayor a menor, false -> Ordenar de menor a
     * mayor
     * @return Retorna un ArrayList<cantanteFamoso> ordenado
     */
    public static ArrayList<cantanteFamoso> quickSort(ArrayList<cantanteFamoso> list, boolean tipo) {
        ArrayList<cantanteFamoso> temp = new ArrayList<>(list);
        quickSortHelper(temp, 0, temp.size() - 1, tipo);
        return temp;
    }

    private static void quickSortHelper(ArrayList<cantanteFamoso> list, int low, int high, boolean tipo) {
        if (low < high) {
            int pi = partition(list, low, high, tipo);
            quickSortHelper(list, low, pi - 1, tipo);
            quickSortHelper(list, pi + 1, high, tipo);
        }
    }

    private static int partition(ArrayList<cantanteFamoso> list, int low, int high, boolean tipo) {
        //int pivot = arr[high];
        int pivot = list.get(high).getTotalVentas();
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            //if (arr[j] < pivot) {
            if (tipo) {
                if (list.get(j).getTotalVentas() > pivot) {
                    i++;
                    //int temp = arr[i];
                    //arr[i] = arr[j];
                    //arr[j] = temp;
                    cantanteFamoso temp = new cantanteFamoso(list.get(i));
                    list.set(i, new cantanteFamoso(list.get(j)));
                    list.set(j, temp);
                }
            } else {
                if (list.get(j).getTotalVentas() < pivot) {
                    i++;
                    //int temp = arr[i];
                    //arr[i] = arr[j];
                    //arr[j] = temp;
                    cantanteFamoso temp = new cantanteFamoso(list.get(i));
                    list.set(i, new cantanteFamoso(list.get(j)));
                    list.set(j, temp);
                }
            }
        }
        //int temp = arr[i + 1];
        //arr[i + 1] = arr[high];
        //arr[high] = temp;
        cantanteFamoso temp = new cantanteFamoso(list.get(i + 1));
        list.set(i + 1, new cantanteFamoso(list.get(high)));
        list.set(high, temp);
        return i + 1;
    }
}
