package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "food")
public class Food {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @NotBlank
  private String name;

  @NotBlank
  private String type; 

  @Column(name = "nutrient_protein")
  private boolean nutrientProtein;

  @Column(name = "nutrient_carb")
  private boolean nutrientCarb;  

  @Column(name = "nutrient_fat")
  private boolean nutrientFat;

  @Column(name = "nutrient_vitamin")
  private boolean nutrientVitamin;

  @NotBlank
  private String spicy; 

  @NotNull
  @DecimalMin("0.00")
  private BigDecimal price;

  public Food() {}

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getType() { return type; }
  public void setType(String type) { this.type = type; }

  public boolean isNutrientProtein() { return nutrientProtein; }
  public void setNutrientProtein(boolean nutrientProtein) { this.nutrientProtein = nutrientProtein; }

  public boolean isNutrientCarb() { return nutrientCarb; }
  public void setNutrientCarb(boolean nutrientCarb) { this.nutrientCarb = nutrientCarb; }

  public boolean isNutrientFat() { return nutrientFat; }
  public void setNutrientFat(boolean nutrientFat) { this.nutrientFat = nutrientFat; }

  public boolean isNutrientVitamin() { return nutrientVitamin; }
  public void setNutrientVitamin(boolean nutrientVitamin) { this.nutrientVitamin = nutrientVitamin; }

  public String getSpicy() { return spicy; }
  public void setSpicy(String spicy) { this.spicy = spicy; }

  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }
}
