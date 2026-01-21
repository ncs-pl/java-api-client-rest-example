package fr.univorleans.webapis;

import org.json.JSONObject;

public class Person {
  private int id;
  private String lastname;
  private String firstname;
  private int age;
  private boolean is_alive;

  public int getAge() {
    return age;
  }

  public int getId() {
    return id;
  }

  public String getFirstname() {
    return firstname;
  }

  public String getLastname() {
    return lastname;
  }

  public boolean getIs_alive() {
    return is_alive;
  }

  Person fromJson(JSONObject o) {
    this.id = o.getNumber("id").intValue();
    this.lastname = o.getString("lastname");
    this.firstname = o.getString("firstname");
    this.age = o.getNumber("age").intValue();
    this.is_alive = o.getBoolean("is_alive");
  }
}
