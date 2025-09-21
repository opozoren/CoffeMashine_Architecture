package configs;

import dao.IngridientRepository;
import dao.ReceipesRepository;
import fabrica.IngridientFabrica;
import fabrica.IngridientsDictionary;
import mashine.CoffeMashine;
import mashine.parts.Boiler;
import mashine.parts.CoffeGrinder;
import mashine.parts.Nozzle;
import mashine.parts.Turk;
import services.IngridientService;
import services.ReceipesFounderService;
import services.ReceipesService;
import utils.DbProperties;

import java.io.IOException;

public class CoffeFounderConfig {
    private final DbProperties dbProperties;
    private final IngridientFabrica ingridientFabrica;
    private final IngridientsDictionary ingridientsDictionary;
    private final ReceipesFounderService receipesFounderService;
    private final ReceipesService receipesService;
    private final ReceipesRepository receipesRepository;
    public CoffeFounderConfig() throws IOException {
        dbProperties = new DbProperties();
         ingridientsDictionary = new IngridientsDictionary() ;
         ingridientFabrica = new IngridientFabrica(ingridientsDictionary);
         receipesRepository = new ReceipesRepository(dbProperties);
         receipesService = new ReceipesService(receipesRepository,ingridientFabrica);
         receipesFounderService = new ReceipesFounderService(receipesService,ingridientFabrica);
    }
    public String start(String[] mass){
        String coffee = receipesFounderService.getNameOfDrink(mass);
        return coffee;
    }

}
