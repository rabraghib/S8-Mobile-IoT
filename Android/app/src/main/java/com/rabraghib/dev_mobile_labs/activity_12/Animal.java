package com.rabraghib.dev_mobile_labs.activity_12;

import java.io.Serializable;

public class Animal implements Serializable {
  private String name;
  private int imageResId;
  private int soundResId;
  private String description;

  public Animal(String name, int imageResId, int soundResId, String description) {
    this.name = name;
    this.imageResId = imageResId;
    this.soundResId = soundResId;
    this.description = description;
  }

  public String getName() {
    return name;
  }

  public int getImageResId() {
    return imageResId;
  }

  public int getSoundResId() {
    return soundResId;
  }

  public String getDescription() {
    return description;
  }
}
