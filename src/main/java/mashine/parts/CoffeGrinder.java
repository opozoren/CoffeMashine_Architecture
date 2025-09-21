package mashine.parts;

import model.Coffee;

public class CoffeGrinder {

    public int grind(Coffee coffee){
        int time = coffee.getDopTimeProcessing();
        return time;
    }
}
