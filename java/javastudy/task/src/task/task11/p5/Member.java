package task.task11.p5;

public class Member {
  private final String name;
  private final int height;
  private final int weight;
  private final String nation;

  public Member(final String name, final int height, final int weight, final String nation) {
    this.name = name;
    this.height = height;
    this.weight = weight;
    this.nation = nation;
  }

  @Override
  public String toString() {
    // noinspection StringBufferReplaceableByString
    StringBuilder sb = new StringBuilder();
    sb.append("이름: ").append(this.name).append(System.lineSeparator());
    sb.append("신장: ").append(this.height).append(System.lineSeparator());
    sb.append("몸무게: ").append(this.weight).append(System.lineSeparator());
    sb.append("국가: ").append(this.nation);
    return sb.toString();
  }

  public boolean searchName(String name) { return this.name.toLowerCase().contains(name.toLowerCase()); }
}
