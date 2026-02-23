package sb.sbs.study.jpa.product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/s/product")
public class ProductController {
  private final IProductRepository repo;

  public ProductController(IProductRepository repo) {
    this.repo = repo;
  }

  @GetMapping("")
  public String getProductList(Model model) {
    model.addAttribute("products", repo.findAll());
    return "study/ch04/product-list";
  }

  @GetMapping("/index")
  public String index() {
    return "study/ch04/index";
  }

  @GetMapping("/product/new")
  public String newProduct(Model model) {
    model.addAttribute("product", new Product());
    return "study/ch04/product-new";
  }
}
