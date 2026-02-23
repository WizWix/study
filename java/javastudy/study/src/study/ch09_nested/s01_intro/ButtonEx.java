package study.ch09_nested.s01_intro;

class Button {
  ClickListener listener;

  void setOnClickListener(ClickListener l) { this.listener = l; }

  void touch() { listener.onClick(); }

  // Functional Interface: Interface with only one abstract method. May have static or default methods.
  @SuppressWarnings("UnnecessaryModifier")
  @FunctionalInterface
  static interface ClickListener {
    void onClick();
  }
}

class CallListener implements Button.ClickListener {
  @Override
  public void onClick() { System.out.println("Call"); }
}

class MessageListener implements Button.ClickListener {
  @Override
  public void onClick() { System.out.println("Send message"); }
}

@SuppressWarnings("CommentedOutCode")
class Window {
  final String s1 = "홍길동";
  final String s2 = "홍길서";

  final Button b1 = new Button();
  final Button b2 = new Button();

  final Button.ClickListener listener = () -> System.out.println("Calling " + s1);
  /*
  Button.ClickListener listener = new Button.ClickListener() {
    @Override
    public void onClick() { System.out.println("Calling"); }
  };
   */

  @SuppressWarnings("CommentedOutCode")
  Window() {
    b1.setOnClickListener(listener);
    b2.setOnClickListener(() -> System.out.println("Sending Message to " + s2));
    /*
    b2.setOnClickListener(new Button.ClickListener() {
      @Override
      public void onClick() { System.out.println("Sending Message"); }
    });
     */
  }
}

public class ButtonEx {
  public static void main(String[] args) {
    Button b = new Button();
    b.setOnClickListener(new CallListener());
    b.touch();
    b.setOnClickListener(new MessageListener());
    b.touch();

    System.out.println("================");

    Window w = new Window();
    w.b1.touch();
    w.b2.touch();
  }
}
