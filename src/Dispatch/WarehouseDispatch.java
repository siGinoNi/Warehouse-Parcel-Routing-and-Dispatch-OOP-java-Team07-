package Dispatch;

import model.GUI.WareHouse;
import model.*;
import Exception.*;
import java.util.ArrayList;

public class WarehouseDispatch {
  private Warehouse warehouse;
  private ArrayList<Vehicle> vehicles;

  public WarehouseDispatch(Warehouse warehouse){
    this.warehouse = warehouse;
    this.vehicles = new ArrayList<>();
  }
  
}
