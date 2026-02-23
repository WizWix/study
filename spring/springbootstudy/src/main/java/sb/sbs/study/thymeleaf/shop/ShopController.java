package sb.sbs.study.thymeleaf.shop;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/s/shop")
@RequiredArgsConstructor
public class ShopController {
  private final IShopItemRepository shopItemRepo;

  @GetMapping("/second")
  String shop2() {
    return "study/ch05/shop2";
  }

  @GetMapping("/{id}")
  String shopItem(Model model, @PathVariable("id") long id) {
    shopItemRepo.findById(id).ifPresent(shopItem -> {
      model.addAttribute("shopItem", shopItem);
    });
    return "study/ch05/shop-item";
  }

  @GetMapping("/list")
  String shopItemList(Model model) {
    List<ShopItem> shopItems = shopItemRepo.findAll();
    model.addAttribute("shopItems", shopItems);
    return "study/ch05/shop-list";
  }

  @GetMapping("/list2")
  String shopItemList2(Model model) {
    List<ShopItem> shopItems = shopItemRepo.findAll();
    model.addAttribute("shopItems", shopItems);
    return "study/ch05/shop-list2";
  }
}
