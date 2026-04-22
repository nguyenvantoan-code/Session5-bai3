package com.restaurant.bai3.service;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishServiceImpl implements AdminDishService {

    private final List<Dish> dishes = new ArrayList<>();

    public AdminDishServiceImpl() {
        dishes.add(new Dish(1L, "Cơm chiên hải sản", 75000.0, true));
        dishes.add(new Dish(2L, "Lẩu nấm chay", 120000.0, true));
        dishes.add(new Dish(3L, "Bò lúc lắc", 145000.0, false));
        dishes.add(new Dish(4L, "Gỏi cuốn tôm thịt", 55000.0, true));
        dishes.add(new Dish(5L, "Cá hồi áp chảo", 185000.0, false));
    }

    @Override
    public List<Dish> getAllDishes() {
        return dishes;
    }

    @Override
    public Dish findById(Long id) {
        for (Dish dish : dishes) {
            if (dish.getId().equals(id)) {
                return dish;
            }
        }
        return null;
    }
}