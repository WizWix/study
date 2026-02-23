package study.ch07_inherit.s03_abs;

abstract class HttpServlet {
  public abstract void service();
}

class LoginService extends HttpServlet {
  @Override
  public void service() {
    System.out.println("Logging in");
  }
}

class FileDownloadServelet extends HttpServlet {
  @Override
  public void service() {
    System.out.println("Downloading file");
  }
}

public class QuizEx {
  public static void main(String[] args) {
    m(new LoginService());
    m(new FileDownloadServelet());
  }

  private static void m(HttpServlet h) {
    h.service();
  }
}
