package com.moiseyev.homework30.builder;

public class Door {
  private String material;
  private int height;
  private int width;
  private String color;
  private String handleType;
  private boolean lockContains;

  public String getMaterial() {
    return material;
  }

  public void setMaterial(String material) {
    this.material = material;
  }

  public int getHeight() {
    return height;
  }

  public void setHeight(int height) {
    this.height = height;
  }

  public int getWidth() {
    return width;
  }

  public void setWidth(int width) {
    this.width = width;
  }

  public String getColor() {
    return color;
  }

  public void setColor(String color) {
    this.color = color;
  }

  public String getHandleType() {
    return handleType;
  }

  public void setHandleType(String handleType) {
    this.handleType = handleType;
  }

  public boolean isLockContains() {
    return lockContains;
  }

  public void setLockContains(boolean lockContains) {
    this.lockContains = lockContains;
  }

  @Override
  public String toString() {
    return "Door{" +
            "material='" + material + '\'' +
            ", height=" + height +
            ", width=" + width +
            ", color='" + color + '\'' +
            ", handleType='" + handleType + '\'' +
            ", lockContains=" + lockContains +
            '}';
  }
}
