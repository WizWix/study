package task.proj01;

import java.util.Objects;

public class MMSMember implements Cloneable {
  public int id;
  public String name;
  public String addr;
  public String nation;
  public String email;
  public int age;

  public MMSMember(final int id, final String name, final String addr, final String nation, final String email, final int age) {
    this(name, addr, nation, email, age);
    this.id = id;
  }

  public MMSMember(final String name, final String addr, final String nation, final String email, final int age) {
    this.name = name;
    this.addr = addr;
    this.nation = nation;
    this.email = email;
    this.age = age;
  }

  @Override
  public int hashCode() { return Objects.hash(name, addr, nation, email, age); }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof final MMSMember mmsMember)) return false;
    return age == mmsMember.age && Objects.equals(name, mmsMember.name) && Objects.equals(addr, mmsMember.addr)
      && Objects.equals(nation, mmsMember.nation) && Objects.equals(email, mmsMember.email);
  }

  @Override
  public MMSMember clone() {
    try {
      return (MMSMember) super.clone();
    } catch (CloneNotSupportedException ignored) {
     return new MMSMember(id, name, addr, nation, email, age);
    }
  }

  @Override
  public String toString() { return "[이름=%s][이메일=%s][나이=%d][국가=%s][주소=%s]".formatted(name, email, age, nation, addr); }
}
