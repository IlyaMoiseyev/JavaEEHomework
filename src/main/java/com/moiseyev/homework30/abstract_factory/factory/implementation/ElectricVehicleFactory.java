package com.moiseyev.homework30.abstract_factory.factory.implementation;

import com.moiseyev.homework30.abstract_factory.factory.VehicleFactory;
import com.moiseyev.homework30.abstract_factory.model.Bike;
import com.moiseyev.homework30.abstract_factory.model.Car;
import com.moiseyev.homework30.abstract_factory.model.implementation.bike.ElectricBike;
import com.moiseyev.homework30.abstract_factory.model.implementation.bike.ElectricCar;

public class ElectricVehicleFactory implements VehicleFactory {
  @Override
  public Car getCar() {
    return new ElectricCar();
  }

  @Override
  public Bike getBike() {
    return new ElectricBike();
  }
}
