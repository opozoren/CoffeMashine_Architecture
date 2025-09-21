package model;

import model.abstracts.Ingridient;
import mashine.CoffeMashine;

public class Coffee extends Ingridient {
    public Coffee() {
        super("Коффе");
    }

    public Coffee(String name, int requiredTemperature, int speed_processing, int dopTimeProcessing) {
        super("Коффе", requiredTemperature, speed_processing, dopTimeProcessing);
    }

    @Override
    public int getTimeProcessing(CoffeMashine coffeMashine) {
       int time =  coffeMashine.getCoffeGrinder().grind(this)
            + coffeMashine.getTurk().coock(this);
       return time;
    }

}
