package com.guat.smartshop.controller;

import com.guat.smartshop.entity.Category;
import com.guat.smartshop.entity.Product;
import com.guat.smartshop.service.CategoryService;
import com.guat.smartshop.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * 分类管理控制器
 * - 分类列表
 * - 新增分类
 * - 编辑分类
 * - 删除分类
 */
@Controller
@RequestMapping("/category")
public class CategoryController {

    private static final Logger log = LoggerFactory.getLogger(CategoryController.class);

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    /**
     * 分类列表
     */
    @GetMapping("/list")
    public String list(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        model.addAttribute("title", "分类管理 - 智慧商品信息管理系统");
        return "category/list";
    }

    /**
     * 新增分类页面
     */
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("title", "新增分类 - 智慧商品信息管理系统");
        return "category/add";
    }

    /**
     * 新增分类处理
     */
    @PostMapping("/add")
    public String add(@ModelAttribute Category category, RedirectAttributes redirectAttributes) {
        log.info("====== 新增分类：name={} ======", category.getName());
        categoryService.save(category);
        redirectAttributes.addFlashAttribute("success", "分类添加成功！");
        return "redirect:/category/list";
    }

    /**
     * 编辑分类页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable("id") Integer id, Model model) {
        Category category = categoryService.findById(id);
        if (category == null) {
            return "redirect:/category/list";
        }
        model.addAttribute("category", category);
        model.addAttribute("title", "编辑分类 - 智慧商品信息管理系统");
        return "category/edit";
    }

    /**
     * 编辑分类处理
     */
    @PostMapping("/edit")
    public String edit(@ModelAttribute Category category, RedirectAttributes redirectAttributes) {
        log.info("====== 编辑分类：id={}, name={} ======", category.getId(), category.getName());
        categoryService.update(category);
        redirectAttributes.addFlashAttribute("success", "分类更新成功！");
        return "redirect:/category/list";
    }

    /**
     * 删除分类
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        log.info("====== 删除分类：id={} ======", id);

        // 检查该分类下是否有商品
        List<Product> products = productService.findByCatId(id);
        if (products != null && !products.isEmpty()) {
            redirectAttributes.addFlashAttribute("error",
                    "该分类下还有 " + products.size() + " 个商品，请先删除或移动这些商品后再删除分类！");
            return "redirect:/category/list";
        }

        categoryService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "分类删除成功！");
        return "redirect:/category/list";
    }
}