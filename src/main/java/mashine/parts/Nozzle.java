package mashine.parts;

import model.abstracts.WetNozzleIngridient;

public class Nozzle {

    public int heat(WetNozzleIngridient ingridient){
        int time =ingridient.getSpeed_processing() *
                (ingridient.getRequiredTemperature() - ingridient.getInitialTemperature())
                + ingridient.getDopTimeProcessing();
        return time;
    }

}
