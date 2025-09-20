package com.example.demo.controller;

import com.example.demo.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;

@Controller
public class HomeController {

  @GetMapping("/")
  public String home(Model model) {
    Food f = new Food();
    f.setName("ยำหมูยอ");
    f.setType("ยำ");
    f.setNutrientProtein(true);
    f.setNutrientCarb(false);
    f.setNutrientFat(true);
    f.setNutrientVitamin(true);
    f.setSpicy("เผ็ดน้อย");
    f.setPrice(new BigDecimal("35"));
    model.addAttribute("food", f);
    return "index"; 
  }
}
