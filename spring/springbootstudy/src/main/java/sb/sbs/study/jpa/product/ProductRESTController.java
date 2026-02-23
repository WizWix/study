package sb.sbs.study.jpa.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/s/api/product")
public class ProductRESTController {
  private final IProductRepository repo;

  public ProductRESTController(IProductRepository repo) {
    this.repo = repo;
  }

  @PostMapping
  public String addProduct(Product p) {
    repo.save(p);
    return "Added new Product";
  }

  @GetMapping("/delete/{id}")
  public String deleteProduct(@PathVariable int id) {
    repo.deleteById(id);
    return "Deleted a Product with id: " + id;
  }

  @GetMapping
  public Iterable<Product> getAll() {
    return repo.findAll();
  }

  @GetMapping("/{id}")
  public Product getProduct(@PathVariable int id) {
    return repo.findById(id).orElse(null);
  }
}
