package mashine.parts;

import model.products.fboiler.Water;

public class Boiler {
    public int heat(Water water){
        int time =water.getSpeed_processing() *
                (water.getRequiredTemperature() - water.getInitialTemperature())
                + water.getDopTimeProcessing();
        return time;
    }
}
