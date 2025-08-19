package edu.controller;

import edu.model.entity.Category;
import edu.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(Model model) {

        model.addAttribute("categoryList", categoryService.findAll());
        return "category/list";
    }


    @GetMapping("/add")
    public String showFormAdd(Model model) {

        model.addAttribute("category", new Category());

        return "category/add";
    }


    @PostMapping("/add")
    public String addCategory(
            @Valid @ModelAttribute Category category,
            BindingResult result) {

        // Nếu có lỗi validate thì quay lại form add
        if (result.hasErrors()) return "category/add";

        // Nếu không có lỗi thì lưu Category mới vào DB qua service
        categoryService.save(category);

        // Sau khi lưu thành công, redirect về trang danh sách
        return "redirect:/categories";
    }
}
