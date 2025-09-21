package mashine.parts;

import model.Coffee;

public class Turk {

    public int coock(Coffee coffee){
        int time = coffee.getSpeed_processing() * (
                coffee.getRequiredTemperature() - coffee.getInitialTemperature()
                );
        return time;
    }
}
