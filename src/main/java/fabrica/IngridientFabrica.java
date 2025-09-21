package fabrica;

import model.abstracts.Ingridient;

import java.util.Map;

public class IngridientFabrica {
    private final Map<String, Ingridient> ingridientMap;

    public IngridientFabrica(IngridientsDictionary ingridientsDictionary) {
        this.ingridientMap = ingridientsDictionary.getInitialDictionaryIngridients();
    }

    public Ingridient getIngridient(String key){
        return ingridientMap.get(key);
    }
}
