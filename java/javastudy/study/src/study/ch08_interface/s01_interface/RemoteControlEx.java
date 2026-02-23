package study.ch08_interface.s01_interface;

import lombok.Getter;

// abstract class is much more flexible. with it, this won't have these messy implementations.
// but class cannot extend multiple abstract classes.
interface RemoteControl {
  // interface field must be 'public static final'
  int MAX_VOLUME = 10;
  int MIN_VOLUME = 0;

  // 'static' method must have its body
  static void changeBattery() {
    System.out.println("Battery changed");
  }

  void turnOn();

  // using 'abstract' in interface is unnecessary
  void turnOff();

  // 'default' method must have its body
  default void setMute(boolean mute) { internalSetMute(mute); }

  // 'private' method must have its body
  private void internalSetMute(boolean mute) {
    setMuteState(mute);
    System.out.println(this.getClass().getSimpleName() + (mute ? " is Muted" : " is Unmuted"));
  }

  void setMuteState(boolean mute);

  default void setVolume(int volume) { internalSetVolume(volume); }

  int getVolume();

  private void internalSetVolume(int volume) {
    if (volume > MIN_VOLUME) {
      if (volume > MAX_VOLUME) volume = MAX_VOLUME;
      setVolumeState(volume);
    } else {
      setMuteState(true);
      setVolumeState(MIN_VOLUME);
    }
    System.out.println(this.getClass().getSimpleName() + " Volume: " + getVolume());
  }

  void setVolumeState(int volume);
}

@Getter
class Television implements RemoteControl {
  private int channel;
  private int volume;
  private boolean mute;

  @Override
  public void turnOn() { System.out.println("Turn on Television"); }

  @Override
  public void turnOff() { System.out.println("Turn off Television"); }

  @Override
  public void setMuteState(final boolean mute) { this.mute = mute; }

  @Override
  public void setVolumeState(final int volume) { this.volume = volume; }

  public void setChannel(int channel) {
    this.channel = channel;
    System.out.println(this.getClass().getSimpleName() + " Channel: " + getChannel());
  }
}

@Getter
class Audio implements RemoteControl {
  private boolean mute;
  private int volume;

  @Override
  public void turnOn() { System.out.println("Turn on Audio"); }

  @Override
  public void turnOff() { System.out.println("Turn off Audio"); }

  @Override
  public void setMuteState(final boolean mute) { this.mute = mute; }

  @Override
  public void setVolumeState(final int volume) { this.volume = volume; }
}

class RCImpl {
  RemoteControl r = new Television();

  RCImpl() {}

  RCImpl(RemoteControl r) {
    this.r = r;
    r.turnOn();
    r.setVolume(5);
  }

  void m1() {
    RemoteControl r1 = new Audio();
    r1.turnOn();
    r1.setVolume(5);
  }

  void m2(RemoteControl rc) {
    rc.turnOn();
    rc.setVolume(5);
  }
}

public class RemoteControlEx {
  public static void main(String[] args) {
    RemoteControl r1 = new Television();
    RemoteControl r2 = new Audio();

    r1.turnOn();
    r1.setVolume(5);
    r1.setMute(true);
    // noinspection CastCanBeRemovedNarrowingVariableType
    ((Television) r1).setChannel(10);
    r1.turnOff();

    System.out.println("--------------------");
    r2.turnOn();
    r2.setVolume(0);
    RemoteControl.changeBattery();
    r2.turnOff();

    System.out.println("====================");

    RCImpl r = new RCImpl();
    r.r.turnOn();
    r.r.setVolume(5);

    System.out.println("--------------------");

    r = new RCImpl(new Audio());

    System.out.println("--------------------");

    r = new RCImpl();
    r.m1();

    System.out.println("--------------------");

    r.m2(new Television());
  }
}
