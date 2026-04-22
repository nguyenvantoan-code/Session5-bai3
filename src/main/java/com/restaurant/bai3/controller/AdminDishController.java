package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.AdminDishService;
import com.restaurant.common.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {

    private final AdminDishService adminDishService;

    @Autowired
    public AdminDishController(AdminDishService adminDishService) {
        this.adminDishService = adminDishService;
    }

    @GetMapping("/dishes")
    public String showDishList(Model model,
                               @RequestParam(value = "error", required = false) String error) {
        List<Dish> dishes = adminDishService.getAllDishes();
        model.addAttribute("dishes", dishes);

        if (error != null) {
            model.addAttribute("errorMessage", error);
        }

        return "bai3/dish-list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Dish dish = adminDishService.findById(id);

        if (dish == null) {
            return "redirect:/bai3/dishes?error=Không tìm thấy món ăn yêu cầu!";
        }

        model.addAttribute("dish", dish);
        return "bai3/edit-dish";
    }
}