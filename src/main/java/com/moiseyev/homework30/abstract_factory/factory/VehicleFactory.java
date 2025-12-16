package com.moiseyev.homework30.abstract_factory.factory;

import com.moiseyev.homework30.abstract_factory.model.Bike;
import com.moiseyev.homework30.abstract_factory.model.Car;

public interface VehicleFactory {
  Car getCar();
  Bike getBike();
}
