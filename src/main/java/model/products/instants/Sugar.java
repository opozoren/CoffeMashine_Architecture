package model.products.instants;

import model.abstracts.DryIngridient;
import mashine.CoffeMashine;

public class Sugar extends DryIngridient {
    public Sugar() {
        super("Сахар");
    }

    public Sugar(String name, int requiredTemperature, int speed_processing, int dopTimeProcessing) {
        super(name, requiredTemperature, speed_processing, dopTimeProcessing);
    }

    @Override
    public int getTimeProcessing(CoffeMashine coffeMashine) {
        return 0;
    }
}
