package model.abstracts;

public abstract class WetIngridient extends Ingridient {

  public WetIngridient() {
  }
  public WetIngridient(String name){
      super(name);
  }
  public WetIngridient(String name, int requiredTemperature, int speed_processing, int dopTimeProcessing) {
    super(name, requiredTemperature, speed_processing, dopTimeProcessing);
  }
}
  
  

