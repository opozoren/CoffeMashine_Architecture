package configs;

import dao.IngridientRepository;
import fabrica.IngridientFabrica;
import fabrica.IngridientsDictionary;
import mashine.CoffeMashine;
import mashine.parts.Boiler;
import mashine.parts.CoffeGrinder;
import mashine.parts.Nozzle;
import mashine.parts.Turk;
import services.IngridientService;
import utils.DbProperties;

import java.io.IOException;
import java.sql.Time;

public class CoockingTimeConfig {
    private final DbProperties dbProperties;
    private final IngridientFabrica ingridientFabrica;
    private final IngridientService ingridientService;
    private final Boiler boiler;
    private  final Nozzle nozzle;
    private final Turk turk;
    private final IngridientRepository ingridientRepository;
    private final CoffeGrinder coffeGrinder;
    private final CoffeMashine coffeMashine;
    private final IngridientsDictionary ingridientsDictionary;

    public CoockingTimeConfig() throws IOException {
        dbProperties = new DbProperties();
        ingridientsDictionary = new IngridientsDictionary() ;
        ingridientFabrica = new IngridientFabrica(ingridientsDictionary);
        ingridientRepository = new IngridientRepository(dbProperties);
        ingridientService = new IngridientService(ingridientRepository,ingridientFabrica);
        boiler = new Boiler() ;
        nozzle = new Nozzle() ;
        turk = new Turk();
        coffeGrinder = new CoffeGrinder();
        coffeMashine = new CoffeMashine(
                coffeGrinder,nozzle,boiler,ingridientService,turk);
    }
    public void start(String[] mass){
       int time = coffeMashine.prepare(mass);
        System.out.println("Время приготовления: " + time);
    }
}
