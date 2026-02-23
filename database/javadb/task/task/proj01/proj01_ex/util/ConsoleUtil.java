package task.proj01.proj01_ex.util;

import task.proj01.proj01_ex.mms.member.vo.Member;

import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleUtil {

  // 1. 회원등록의 정보입력
  public Member getNewMember(Scanner sc) {
    System.out.println("등록할 회원정보를 입력하세요");
    System.out.print("이름 : ");
    String name = sc.next();

    System.out.print("주소 : ");
    String addr = sc.next();

    System.out.print("이메일 : ");
    String email = sc.next();

    System.out.print("국가: ");
    String nation = sc.next();

    System.out.print("나이 : ");
    int age = sc.nextInt();

    return new Member(name, addr, email, nation, age);
  }

  public void printAddSuccessMessage(Member newMember) { // 진행7
    System.out.println(newMember.name + " 회원 정보 추가 성공");
  }

  public void printAddFailMessage(Member newMember) {
    System.out.println(newMember.name + " 회원 정보 추가 실패");
  }

  // 2-1.회원 목록
  public void printMemberList(ArrayList<Member> memberList) {
    if (memberList.isEmpty()) System.out.println("회원이 없음");
    else memberList.forEach(System.out::println);
  }
  // 3.회원 수정
  public String getMember(Scanner sc) {
    System.out.println("갱신할 회원 이름을 입력하세요");
    System.out.print("이름 : ");
    return sc.next();
  }

  public Member getUpdateMember(Scanner sc, Member oldMember) {
    System.out.println("갱신할 회원정보를 입력하세요");
    System.out.print("주소 : ");
    oldMember.addr = sc.next();

    System.out.print("이메일 : ");
    oldMember.email = sc.next();

    System.out.print("국가: ");
    oldMember.nation = sc.next();

    System.out.print("나이 : ");
    oldMember.age = sc.nextInt();

    return oldMember;
  }

  public String deleteMember(Scanner sc) {
    System.out.println("삭제할 회원이름을 입력하세요");
    System.out.print("이름 : ");
    return sc.next();
  }

  public void printModifySuccessMessage(Member updateMember) {
    System.out.println(updateMember.name + " 회원 정보 수정 성공.");
  }

  public void printModifyFailMessage(Member updateMember) {
    System.out.println(updateMember.name + " 회원 정보 수정 실패.");
  }

  // 4.회원삭제
  public void printRemoveSuccessMessage(String name) {
    System.out.println(name + " 회원의 정보 삭제 성공.");
  }

  public void printRemoveFailMessage(String name) {
    System.out.println(name + " 회원의 정보 삭제 실패.");
  }
}
