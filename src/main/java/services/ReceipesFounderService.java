package services;

import fabrica.IngridientFabrica;
import model.abstracts.Ingridient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ReceipesFounderService {
    private final ReceipesService receipesService;
    private final IngridientFabrica ingridientFabrica;
    private final Map<String, List<Ingridient>> groupedMap;
    private List<Ingridient> list = new ArrayList<>();

    public ReceipesFounderService(ReceipesService receipesService, IngridientFabrica ingridientFabrica) {
        this.receipesService = receipesService;
        groupedMap = receipesService.getGropingReceipesByIngridients();
        this.ingridientFabrica = ingridientFabrica;
    }

    public String getNameOfDrink(String[] mass) {
        for (String i : mass) {
            list.add(ingridientFabrica.getIngridient(i));
        }
        for (Map.Entry<String, List<Ingridient>> recMap : groupedMap.entrySet()) {
            if (list.equals(recMap.getValue())) {
                return recMap.getKey();
            }
        }
        System.out.println("Напиток не найден");
        return null;
    }
}
