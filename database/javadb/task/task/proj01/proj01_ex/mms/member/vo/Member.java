package task.proj01.proj01_ex.mms.member.vo;

public class Member {
  public int id;
  public String name; //˝Äş°°Ş
  public String addr;
  public String nation;
  public String email;
  public int age;

  public Member(String name, String addr, String nation, String email, int age) {
    super();
    this.name = name;
    this.addr = addr;
    this.nation = nation;
    this.email = email;
    this.age = age;
  }

  @Override
  public String toString() { return "name = " + name + ", addr = " + addr + ", email = " + email + ", nation = " + nation + ", age = " + age; }
}
