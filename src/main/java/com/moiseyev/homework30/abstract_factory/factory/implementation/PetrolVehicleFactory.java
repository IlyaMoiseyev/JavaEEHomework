package com.moiseyev.homework30.abstract_factory.factory.implementation;

import com.moiseyev.homework30.abstract_factory.factory.VehicleFactory;
import com.moiseyev.homework30.abstract_factory.model.Bike;
import com.moiseyev.homework30.abstract_factory.model.Car;
import com.moiseyev.homework30.abstract_factory.model.implementation.car.PetrolBike;
import com.moiseyev.homework30.abstract_factory.model.implementation.car.PetrolCar;

public class PetrolVehicleFactory implements VehicleFactory {
  @Override
  public Car getCar() {
    return new PetrolCar();
  }

  @Override
  public Bike getBike() {
    return new PetrolBike();
  }
}
