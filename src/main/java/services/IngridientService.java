package services;

import dao.IngridientRepository;
import model.abstracts.Ingridient;
import fabrica.IngridientFabrica;
import utils.StringService;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IngridientService {
    private final IngridientRepository ingridientRepository;
    private  final IngridientFabrica ingridientFabrica;
    private final Map<String,Ingridient> groupedIngridients;
    private final List<String> ungroupedListIngridients;

    public IngridientService(IngridientRepository ingridientRepository,
                             IngridientFabrica ingridientFabrica
    ) throws IOException {
        this.ingridientRepository = ingridientRepository;
        this.ingridientFabrica = ingridientFabrica;
        this.groupedIngridients = new HashMap<>();
        ungroupedListIngridients = ingridientRepository.findALL();
    }

    public Map<String, Ingridient> getGropingIngridientsByProperties() throws IOException {
        int i = 0;
        int length = ungroupedListIngridients.toArray().length;
        while(i < length){
            String ingridient_name = StringService.trimParentless(
                    ungroupedListIngridients.get(i)
            );
            Ingridient ingridient = ingridientFabrica.getIngridient(ingridient_name);
            i++;
            fillIngridientProperties(ingridient,i);
            i += 3;
            groupedIngridients.put(ingridient_name,ingridient);
        }
        return groupedIngridients;
    }
    public void fillIngridientProperties(Ingridient ingridient,int i){
        ingridient.setRequiredTemperature(Integer.parseInt(ungroupedListIngridients.get(i)));
        i++;
        ingridient.setSpeed_processing(Integer.parseInt(ungroupedListIngridients.get(i)));
        i++;
        ingridient.setDopTimeProcessing(Integer.parseInt(ungroupedListIngridients.get(i)));

    }
}
