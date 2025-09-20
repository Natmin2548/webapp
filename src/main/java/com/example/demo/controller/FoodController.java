package com.example.demo.controller;

import com.example.demo.model.Food;
import com.example.demo.repository.FoodRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/food")
public class FoodController {

  private final FoodRepository repo;
  public FoodController(FoodRepository repo) { this.repo = repo; }

  @GetMapping("/new")
  public String newFood(Model model) {
    Food f = new Food();
    f.setName("ยำหมูยอ");
    f.setType("ยำ");
    f.setNutrientProtein(true);
    f.setNutrientVitamin(true);
    f.setSpicy("เผ็ดน้อย");
    f.setPrice(new BigDecimal("35"));
    model.addAttribute("food", f);
    return "addNewFood";
  }

  @PostMapping
  public String createOrUpdate(@Valid @ModelAttribute("food") Food food,
                               BindingResult result,
                               HttpSession session,
                               Model model) {
    if (result.hasErrors()) {
      return (food.getId() == null) ? "addNewFood" : "updateFood";
    }
    Food saved = repo.save(food);   
    session.setAttribute("food", saved);
    model.addAttribute("food", saved);
    return "addNewFoodSuccess";
  }

  @GetMapping("/{id}/edit")
  public String edit(@PathVariable Integer id, Model model) {
    Food f = repo.findById(id).orElseThrow();
    model.addAttribute("food", f);
    return "updateFood";
  }
}
