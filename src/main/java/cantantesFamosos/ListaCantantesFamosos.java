package cantantesFamosos;

import java.util.ArrayList;

public class ListaCantantesFamosos {
    
    ArrayList<cantanteFamoso> listaCantantesFamosos;
    
    public ListaCantantesFamosos() {
        listaCantantesFamosos = new ArrayList<>();
    }
    
    public ArrayList<cantanteFamoso> getListaCantantesFamosos() {
        return listaCantantesFamosos;
    }
    
    public void setCantanteFamoso(cantanteFamoso cantante) {
        listaCantantesFamosos.add(cantante);
    }
}
