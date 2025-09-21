package model.products.fnozzle;

import model.abstracts.DryIngridient;
import mashine.CoffeMashine;
import model.abstracts.WetNozzleIngridient;

public class Cocoa extends WetNozzleIngridient {
    public Cocoa(){
        super("Какао");
    }
    public Cocoa(String name, int requiredTemperature, int speed_processing, int dopTimeProcessing) {
        super(name, requiredTemperature, speed_processing, dopTimeProcessing);
    }

    @Override
    public int getTimeProcessing(CoffeMashine coffeMashine) {
        return coffeMashine.getNozzle().heat(this);
    }
}
