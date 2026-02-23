package study.ch02_start.bean;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
// Bean = DTO
public class Student {
  private String name;
  private ArrayList<String> hobbies;
  private int age;
  private double height;
  private double weight;

  public Student() {
  }

  public Student(String name, int age, ArrayList<String> hobbies) {
    this.name = name;
    this.age = age;
    this.hobbies = hobbies;
  }

  @Override
  public String toString() {
    return "Student[이름=%s][나이=%s][취미=%s][키=%s][몸무게=%s]".formatted(name, age, hobbies.toString(), height, weight);
  }
}
