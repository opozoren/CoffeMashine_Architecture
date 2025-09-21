import configs.CoffeFounderConfig;
import configs.CoockingTimeConfig;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String[] mass = {"Коффе","Молоко","Коффе"};
        var coffeFounderConfig = new CoffeFounderConfig();
        var coockingTImeConfig = new CoockingTimeConfig();
        String coffee = coffeFounderConfig.start(mass);
        if(coffee != null) {
            System.out.println(coffee);
            coockingTImeConfig.start(mass);
        }
    }
}