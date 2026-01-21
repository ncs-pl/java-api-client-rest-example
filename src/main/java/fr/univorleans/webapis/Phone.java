package fr.univorleans.webapis;

import org.json.JSONObject;

public class Phone {
  private int id;
  private String type;
  private String number;
  private String person; // API ref

  public int getId() {
    return id;
  }

  public String getNumber() {
    return number;
  }

  public String getType() {
    return type;
  }

  public String getPerson() {
    return person;
  }

  Phone fromJson(JSONObject o) {
    this.id = o.getNumber("id").intValue();
    this.number = o.getString("number");
    this.type = o.getString("type");
    this.person = o.getString("person");
  }
}
