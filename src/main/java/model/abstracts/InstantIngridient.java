package model.abstracts;

import mashine.CoffeMashine;

public abstract class InstantIngridient extends Ingridient {

  public InstantIngridient(){

  }
  public InstantIngridient(String name){
    super(name);
  }
  public InstantIngridient(String name, int dopTimeProcessing) {
    super(name,24, 0, dopTimeProcessing);
  }

  @Override
  public int getTimeProcessing(CoffeMashine coffeMashine) {
    return 0;
  }
}
