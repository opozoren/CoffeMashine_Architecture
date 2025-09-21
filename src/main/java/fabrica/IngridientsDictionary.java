package fabrica;

import model.Coffee;
import model.products.fnozzle.Cocoa;
import model.abstracts.Ingridient;
import model.products.instants.Sugar;
import model.products.fnozzle.Cream;
import model.products.fnozzle.Milk;
import model.products.fboiler.Water;

import java.util.HashMap;
import java.util.Map;

public class IngridientsDictionary {
    private final Map<String, Ingridient> ingridientsMap;

    public IngridientsDictionary() {
        this.ingridientsMap = new HashMap<>();
        initialDictionary();
    }
    public void registerIngridient(String ingridient, Ingridient cl){
        ingridientsMap.put(ingridient,cl);
    }
    public Map<String, Ingridient> getInitialDictionaryIngridients(){
        return this.ingridientsMap;
    }
    private void initialDictionary(){
        registerIngridient("Молоко",new Milk());
        registerIngridient("Сливки",new Cream());
        registerIngridient("Вода",new Water());
        registerIngridient("Сахар",new Sugar());
        registerIngridient("Какао",new Cocoa());
        registerIngridient("Коффе",new Coffee());
        registerIngridient("Корица",new Coffee());
        registerIngridient("Масло",new Coffee());
    }
}
