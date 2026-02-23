package study.bbs.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import study.bbs.dao.ContentDao;
import study.bbs.dto.ContentDto;

import java.time.LocalDateTime;
import java.util.Locale;

@Controller
public class MybatisBBSController1 {
  @Autowired
  ContentDao dao;

  @RequestMapping("/bbs/delete")
  public String delete(HttpServletRequest req, Model model) {
    return "redirect:/bbs/list";
  }

  @GetMapping("/bbs")
  public String home(Locale locale, Model model) {
    model.addAttribute("serverTime", LocalDateTime.now());
    return "/bbs/home";
  }

  @RequestMapping("/bbs/list")
  public String list(Model model) {
    model.addAttribute("list", dao.listDao());
    return "/bbs/list";
  }

  @RequestMapping("/bbs/view")
  public String view(Model model) {
    model.addAttribute("list", dao.listDao());
    return "/bbs/view";
  }

  @RequestMapping("/bbs/write")
  public String write(HttpServletRequest req, Model model) {
    return "redirect:/bbs/list";
  }

  @RequestMapping("/bbs/write/form")
  public String writeForm(Model model) {
    model.addAttribute("cdto", new ContentDto());
    return "/bbs/writeForm";
  }
}
