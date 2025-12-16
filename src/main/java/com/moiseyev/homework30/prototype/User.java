package com.moiseyev.homework30.prototype;

public class User {
  private String name;
  private int age;
  private String email;
  private int id;

  public User() {
  }

  public User(User userToClone) {
    if (userToClone != null) {
      this.name = userToClone.getName();
      this.age = userToClone.getAge();
      this.email = userToClone.getEmail();
      this.id = userToClone.getId();
    }
  }


  User(String name, int age, String email, int id) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public User clone() {
    return new User(this);
  }

  @Override
  public String toString() {
    return "User{" +
            "name='" + name + '\'' +
            ", age=" + age +
            ", email='" + email + '\'' +
            ", id=" + id +
            '}';
  }
}
