package com.moiseyev.homework30.factory;

public class PhytonDeveloperFactory implements DeveloperFactory {
  @Override
  public Developer createDeveloper() {
    return new PhytonDeveloper();
  }
}
