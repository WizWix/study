package study.bbs.dao;

import study.bbs.dto.ContentDto;

import java.util.ArrayList;

public interface IDao {
  void deleteDao(String strId);

  ArrayList<ContentDto> listDao();

  ContentDto viewDao(String strId);

  void writeDao(String mWriter, String mContent);
}
