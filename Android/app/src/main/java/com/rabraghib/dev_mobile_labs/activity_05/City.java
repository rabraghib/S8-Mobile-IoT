package com.rabraghib.dev_mobile_labs.activity_05;

public class City {
  private String name;
  private int imageResId;

  public City(String name, int imageResId) {
    this.name = name;
    this.imageResId = imageResId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getImageResId() {
    return imageResId;
  }

  public void setImageResId(int imageResId) {
    this.imageResId = imageResId;
  }
}
