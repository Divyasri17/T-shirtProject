package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Entity.Category;
import com.example.demo.Service.CategoryService;

@Controller
public class CategoryController {

    @Autowired
    CategoryService catserv;

    @GetMapping("/category/{type}")
    public String getCategoryPage(@PathVariable String type, Model m) {

        m.addAttribute("type", type);

        List<Category>  dataByCategory = catserv.getDataByCategory(type);

        m.addAttribute("categories", dataByCategory);

        return "category"; // category.html
    }
}