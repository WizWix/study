package task.task08.e2;

import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;

interface Lendable {
  void checkOut(String borrower, String date) throws CannotBorrowBookException;

  void checkIn();
}

class CannotBorrowBookException extends Exception {
  public CannotBorrowBookException() { this("The book is already borrowed"); }

  public CannotBorrowBookException(final String message) { super(message); }
}

@ExtensionMethod({ PrintStreamExtension.class })
class SeparateVolume implements Lendable {
  final String reqNo;
  final String bookTitle;
  final String writer;
  String borrower;
  String checkOutDate;
  boolean isBorrowed;

  public SeparateVolume(final String reqNo, final String bookTitle, final String writer) {
    this.reqNo = reqNo;
    this.bookTitle = bookTitle;
    this.writer = writer;
  }

  @Override
  public void checkOut(String borrower, String date) throws CannotBorrowBookException {
    if (isBorrowed) throw new CannotBorrowBookException();
    else {
      this.borrower = borrower;
      this.checkOutDate = date;
      this.isBorrowed = true;
      System.out.printfn("* [%s]이(가) 대출되었습니다.%n대출인: %s%n대출일: %s", bookTitle, borrower, checkOutDate);
    }
  }

  @Override
  public void checkIn() {
    this.borrower = "";
    this.checkOutDate = "";
    this.isBorrowed = false;
    System.out.printfn("* [%s]이(가) 반납되었습니다.", bookTitle);
  }
}

class CDInfo {
  final String regNo;
  final String title;

  public CDInfo(final String regNo, final String title) {
    this.regNo = regNo;
    this.title = title;
  }
}

@ExtensionMethod({ PrintStreamExtension.class })
class AppCDInfo extends CDInfo implements Lendable {
  String borrower;
  String checkOutDate;
  boolean isBorrowed;

  public AppCDInfo(final String regNo, final String title) { super(regNo, title); }

  @Override
  public void checkOut(final String borrower, final String date) throws CannotBorrowBookException {
    if (isBorrowed) throw new CannotBorrowBookException();
    else {
      this.borrower = borrower;
      this.checkOutDate = date;
      this.isBorrowed = true;
      System.out.printfn("* [%s]이(가) 대출되었습니다.%n대출인: %s%n대출일: %s", title, borrower, checkOutDate);
    }
  }

  @Override
  public void checkIn() {
    this.borrower = "";
    this.checkOutDate = "";
    this.isBorrowed = false;
    System.out.printfn("* [%s]이(가) 반납되었습니다.", title);
  }
}

public class LibraryEx {
  public static void main(String[] args) {
    try {
      SeparateVolume o1 = new SeparateVolume("111-222", "개미", "베르베르");
      AppCDInfo o2 = new AppCDInfo("2022-9001", "Spring");
      o1.checkOut("홍길여", "20220611");
      o2.checkOut("박삼수", "20220319");
      o1.checkIn();
      o2.checkIn();
    } catch (CannotBorrowBookException e) {
      // noinspection CallToPrintStackTrace
      e.printStackTrace();
    }
    System.out.println("====================");
    // this code will raise CannotBorrowBookException
    try {
      SeparateVolume o3 = new SeparateVolume("333-444", "타나토노트", "베르베르");
      o3.checkOut("홍길여", "20220611");
      o3.checkOut("김자바", "20220611");
      o3.checkIn();
    } catch (CannotBorrowBookException e) {
      // noinspection CallToPrintStackTrace
      e.printStackTrace();
    }
  }
}
