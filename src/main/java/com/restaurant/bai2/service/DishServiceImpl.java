package com.restaurant.bai2.service;

import com.restaurant.bai2.common.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    @Override
    public List<Dish> getAllDishes() {
        List<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish(1L, "Cơm chiên hải sản", 75000.0, true));
        dishes.add(new Dish(2L, "Bò lúc lắc", 145000.0, false));
        return dishes;
    }
}