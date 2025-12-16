package com.moiseyev.homework30.builder;

public class DoorBuilder {
  Door door = new Door();

  public DoorBuilder setMaterial(String material) {
    door.setMaterial(material);
    return this;
  }

  public DoorBuilder setHeight(int height) {
    door.setHeight(height);
    return this;
  }

  public DoorBuilder setWidth(int width) {
    door.setWidth(width);
    return this;
  }

  public DoorBuilder setColor(String color) {
    door.setColor(color);
    return this;
  }

  public DoorBuilder setHandleType(String handleType) {
    door.setHandleType(handleType);
    return this;
  }

  public DoorBuilder setLockContains(boolean lockContains) {
    door.setLockContains(lockContains);
    return this;
  }

  public Door build() {
    return door;
  }
}
