package task.proj01.proj01_ex.mms.member.controller;

import task.proj01.proj01_ex.mms.member.action.Action;

import java.util.Scanner;

public class MemberController {
  public void processRequest(Action action, Scanner sc) {
    try { action.execute(sc); } catch (Exception ignored) {}
  }
}
