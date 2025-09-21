package services;

import dao.ReceipesRepository;
import fabrica.IngridientFabrica;
import model.abstracts.Ingridient;
import utils.StringService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReceipesService {
    private  Map<String, List<Ingridient>> receipesMap ;
    private  final ReceipesRepository   receipesRepository;
    private final IngridientFabrica ingridientFabrica;
    private final List<String> ungroupedReceipes;

    public ReceipesService(ReceipesRepository receipesRepository,
                           IngridientFabrica ingridientFabrica) throws IOException {
        this.receipesRepository = receipesRepository;
        this.ingridientFabrica = ingridientFabrica;
        ungroupedReceipes = receipesRepository.findALL();
        receipesMap = new HashMap<>();
    }

    public Map<String, List<Ingridient>> getGropingReceipesByIngridients(){
        int length = ungroupedReceipes.toArray().length;
        int i =0;
        while(i < length){
            String receip = StringService.trimParentless(ungroupedReceipes.get(i));
            i++;
            var ingridientsForReceipList = new ArrayList<Ingridient>();
            while(!ungroupedReceipes.get(i).startsWith("[")){
                Ingridient ingridient = ingridientFabrica.getIngridient(ungroupedReceipes.get(i));
                ingridientsForReceipList.add(ingridient);
                i++;
                if(i == length){
                    break;
                }
            }
            receipesMap.put(receip,ingridientsForReceipList);
        }
        return receipesMap;
    }
}
