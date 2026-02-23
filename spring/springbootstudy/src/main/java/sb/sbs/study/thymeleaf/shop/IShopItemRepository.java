package sb.sbs.study.thymeleaf.shop;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IShopItemRepository extends JpaRepository<ShopItem, Long> {
  // blank
}
