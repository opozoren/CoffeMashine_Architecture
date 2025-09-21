package model.abstracts;

import mashine.CoffeMashine;

public abstract class WetNozzleIngridient extends Ingridient {
    public WetNozzleIngridient() {
    }
    public WetNozzleIngridient(String name){
        super(name);
    }
    public WetNozzleIngridient(String name, int requiredTemperature, int speed_processing, int dopTimeProcessing) {
        super(name, requiredTemperature, speed_processing, dopTimeProcessing);
    }
}
