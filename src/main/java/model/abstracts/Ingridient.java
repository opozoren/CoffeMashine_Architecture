package model.abstracts;

import mashine.CoffeMashine;

public abstract class Ingridient {
  private String name;
  private final int initialTemperature = 24;
  private int requiredTemperature;
  private int speed_processing;
  private int dopTimeProcessing;

  public Ingridient(){

  }
  public Ingridient(String name){
   this.name = name;
  }
  public Ingridient(String name, int requiredTemperature, int speed_processing, int dopTimeProcessing) {
    this.name = name;
    this.requiredTemperature = requiredTemperature;
    this.speed_processing = speed_processing;
    this.dopTimeProcessing = dopTimeProcessing;
  }


  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getInitialTemperature() {
    return initialTemperature;
  }

  public int getRequiredTemperature() {
    return requiredTemperature;
  }

  public void setRequiredTemperature(int requiredTemperature) {
    this.requiredTemperature = requiredTemperature;
  }

  public int getSpeed_processing() {
    return speed_processing;
  }

  public void setSpeed_processing(int speed_processing) {
    this.speed_processing = speed_processing;
  }

  public int getDopTimeProcessing() {
    return dopTimeProcessing;
  }

  public void setDopTimeProcessing(int dopTimeProcessing) {
    this.dopTimeProcessing = dopTimeProcessing;
  }
  public abstract int getTimeProcessing(CoffeMashine coffeMashine);
}
