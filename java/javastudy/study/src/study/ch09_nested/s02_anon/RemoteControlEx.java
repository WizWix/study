package study.ch09_nested.s02_anon;

import helper.ext.StringExtension;
import lombok.experimental.ExtensionMethod;
import org.jetbrains.annotations.NotNull;

interface RemoteControl {
  void turnOn();

  void turnOff();
}

@ExtensionMethod(StringExtension.class)
class Anon2 {
  final RemoteControl r = new RemoteControl() {
    @Override
    public void turnOn() { "Turn on TV".println(); }

    @Override
    public void turnOff() { "Turn off TV".println(); }
  };

  void m1() {
    // Note that 'RemoteControl' is interface, not class
    RemoteControl r2 = new RemoteControl() {
      @Override
      public void turnOn() { "Turn on Audio".println(); }

      @Override
      public void turnOff() { "Turn off Audio".println(); }
    };
    r2.turnOn();
    r2.turnOff();
  }

  void m2(@NotNull RemoteControl r) {
    r.turnOn();
    r.turnOff();
  }
}

@ExtensionMethod(StringExtension.class)
public class RemoteControlEx {
  public static void main(String[] args) {
    Anon2 a = new Anon2();
    a.r.turnOn();
    a.r.turnOff();
    a.m1();
    // Note that 'RemoteControl' is interface, not class
    a.m2(new RemoteControl() {
      @Override
      public void turnOn() { "Turn on Smart TV".println(); }

      @Override
      public void turnOff() { "Turn off Smart TV".println(); }
    });

    "================".println();
  }
}
