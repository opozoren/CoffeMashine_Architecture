package model.products.fboiler;

import model.abstracts.WetIngridient;
import mashine.CoffeMashine;

public class Water extends WetIngridient {
    public Water() {
        super("Вода");
    }
    public Water(int requiredTemperature, int speed_processing, int dopTimeProcessing) {
        super("Вода",requiredTemperature, speed_processing, dopTimeProcessing);
    }
    @Override
    public int getTimeProcessing(CoffeMashine coffeMashine) {
        return coffeMashine.getBoiler().heat(this);
    }
}
