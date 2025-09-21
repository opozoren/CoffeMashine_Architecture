package model.products.fnozzle;

import model.abstracts.WetIngridient;
import mashine.CoffeMashine;
import model.abstracts.WetNozzleIngridient;

public class Cream extends WetNozzleIngridient {
    public Cream(){
        super("Сливки");
    }


    public Cream(int requiredTemperature, int speed_processing, int dopTimeProcessing) {
        super("Сливки", requiredTemperature, speed_processing, dopTimeProcessing);
    }
    @Override
    public int getTimeProcessing(CoffeMashine coffeMashine) {
        return coffeMashine.getNozzle().heat(this);
    }

}
