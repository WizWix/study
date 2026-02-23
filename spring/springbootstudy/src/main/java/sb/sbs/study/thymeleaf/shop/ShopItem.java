package sb.sbs.study.thymeleaf.shop;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "sc05_shopitem")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShopItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  @Column
  private String itemName;
  @Column
  private int price;
  @Column
  private String itemDetail;
  @Column
  private LocalDateTime regTime;
  @Column
  private LocalDateTime updateTime;
}
