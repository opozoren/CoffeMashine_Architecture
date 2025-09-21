package model.products.fnozzle;

import model.abstracts.WetIngridient;
import mashine.CoffeMashine;
import model.abstracts.WetNozzleIngridient;

public class Milk extends WetNozzleIngridient {
    public Milk() {
        super("Молоко");
    }

    public Milk(int requiredTemperature, int speed_processing, int dopTimeProcessing) {
        super("Молоко", requiredTemperature, speed_processing, dopTimeProcessing);
    }
    @Override
    public int getTimeProcessing(CoffeMashine coffeMashine) {
        return coffeMashine.getNozzle().heat(this);
    }
}
