package task.task08.e1;

import org.jetbrains.annotations.NotNull;

interface Command {
  void execute();
}

class WriteCommand implements Command {
  @Override
  public void execute() { System.out.println("Write an article"); }
}

class ListCommand implements Command {
  @Override
  public void execute() { System.out.println("Show a list"); }
}

class CommandProcess {
  public void process(@NotNull Command command) { command.execute(); }
}

public class PolyEx {
  public static void main(String[] args) {
    CommandProcess c = new CommandProcess();
    WriteCommand w = new WriteCommand();
    ListCommand l = new ListCommand();

    c.process(w);
    c.process(l);
  }
}
