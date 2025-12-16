package com.moiseyev.homework30.abstract_factory;

import com.moiseyev.homework30.abstract_factory.factory.VehicleFactory;
import com.moiseyev.homework30.abstract_factory.factory.implementation.PetrolVehicleFactory;
import com.moiseyev.homework30.abstract_factory.model.Bike;
import com.moiseyev.homework30.abstract_factory.model.Car;

public class Main {
  public static void main(String[] args) {
    VehicleFactory factory = new PetrolVehicleFactory();
    Car car = factory.getCar();
    Bike bike = factory.getBike();

    car.startEngine();
    bike.startEngine();
  }
}
