package mashine;

import mashine.parts.Boiler;
import mashine.parts.CoffeGrinder;
import mashine.parts.Nozzle;
import mashine.parts.Turk;
import model.abstracts.Ingridient;
import services.IngridientService;
import utils.StringService;

import java.io.IOException;
import java.util.Map;

public class CoffeMashine {
    private CoffeGrinder coffeGrinder;
    private Nozzle nozzle;
    private Boiler boiler;
    private IngridientService ingridientService;
    private Turk turk;
    private Map<String, Ingridient> groupedMapIngridients;

    public CoffeMashine(CoffeGrinder coffeGrinder, Nozzle nozzle, Boiler boiler,
                        IngridientService ingridientService, Turk turk) throws IOException {
        this.coffeGrinder = coffeGrinder;
        this.nozzle = nozzle;
        this.boiler = boiler;
        this.ingridientService = ingridientService;
        this.turk = turk;
        groupedMapIngridients = ingridientService.getGropingIngridientsByProperties();
    }

    public int prepare(String[] mass){
        String[] uniqueIngridients = StringService.getUniqueStrings(mass);
        int totalTime = 0;
        for(String i:uniqueIngridients){
            var ingr = groupedMapIngridients.get(i);
             totalTime += ingr.getTimeProcessing(this);
        }
        return totalTime;
    }

    public CoffeGrinder getCoffeGrinder() {
        return coffeGrinder;
    }

    public void setCoffeGrinder(CoffeGrinder coffeGrinder) {
        this.coffeGrinder = coffeGrinder;
    }

    public Nozzle getNozzle() {
        return nozzle;
    }

    public void setNozzle(Nozzle nozzle) {
        this.nozzle = nozzle;
    }

    public Boiler getBoiler() {
        return boiler;
    }

    public void setBoiler(Boiler boiler) {
        this.boiler = boiler;
    }

    public IngridientService getIngridientService() {
        return ingridientService;
    }

    public void setIngridientService(IngridientService ingridientService) {
        this.ingridientService = ingridientService;
    }

    public Turk getTurk() {
        return turk;
    }

    public void setTurk(Turk turk) {
        this.turk = turk;
    }
}
