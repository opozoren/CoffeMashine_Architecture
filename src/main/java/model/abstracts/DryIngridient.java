package model.abstracts;

public abstract class DryIngridient extends Ingridient {

  public DryIngridient() {
  }
  public DryIngridient(String name){
    super(name);
  }
  public DryIngridient(String name, int requiredTemperature, int speed_processing, int dopTimeProcessing) {
    super(name, requiredTemperature, speed_processing, dopTimeProcessing);
  }

}
