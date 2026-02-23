package task.proj01.proj01_ex.mms.member.svc;

import task.proj01.proj01_ex.mms.member.dao.MemberDAO;
import task.proj01.proj01_ex.mms.member.db.JdbcUtil;
import task.proj01.proj01_ex.mms.member.vo.Member;

import java.sql.Connection;
import java.util.ArrayList;

public class MemberListService {
  public ArrayList<Member> listMember() {
    Connection con = JdbcUtil.getConnection();
    MemberDAO memberDAO = new MemberDAO(con);
    ArrayList<Member> m = memberDAO.selectMemberList();
    JdbcUtil.close(con);
    return m;
  }
}
