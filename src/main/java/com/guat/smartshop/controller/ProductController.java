package com.guat.smartshop.controller;

import com.guat.smartshop.dto.ProductSearchDTO;
import com.guat.smartshop.entity.Product;
import com.guat.smartshop.entity.Category;
import com.guat.smartshop.service.ProductService;
import com.guat.smartshop.service.CategoryService;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

/**
 * 商品管理控制器
 * - 商品列表（含动态条件查询 + 分页）
 * - 新增商品
 * - 编辑商品
 * - 删除商品
 * - 商品详情
 */
@Controller
@RequestMapping("/product")
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    /**
     * 商品列表 - 支持多条件动态组合查询 + 物理分页
     * 搜索条件保留在隐藏表单域中，翻页时保留查询条件
     */
    @GetMapping("/list")
    public String list(@ModelAttribute ProductSearchDTO searchDTO, Model model) {
        log.info("====== 商品列表查询：name={}, catId={}, minPrice={}, maxPrice={}, pageNum={}, pageSize={} ======",
                searchDTO.getName(), searchDTO.getCatId(), searchDTO.getMinPrice(),
                searchDTO.getMaxPrice(), searchDTO.getPageNum(), searchDTO.getPageSize());

        // 动态条件查询 + 分页
        PageInfo<Product> pageInfo = productService.searchByConditions(searchDTO);

        // 加载分类列表（用于搜索下拉框）
        List<Category> categories = categoryService.findAll();

        // 将搜索条件传给前端，用于保留查询条件
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("products", pageInfo.getList());
        model.addAttribute("categories", categories);
        model.addAttribute("searchDTO", searchDTO);
        model.addAttribute("title", "商品管理 - 智慧商品信息管理系统");

        return "product/list";
    }

    /**
     * 新增商品页面
     */
    @GetMapping("/add")
    public String addPage(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categories);
        model.addAttribute("title", "新增商品 - 智慧商品信息管理系统");
        return "product/add";
    }

    /**
     * 新增商品处理
     */
    @PostMapping("/add")
    public String add(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        log.info("====== 新增商品：name={}, price={}, catId={} ======",
                product.getName(), product.getPrice(), product.getCatId());

        if (product.getReleaseDate() == null) {
            product.setReleaseDate(LocalDate.now());
        }

        productService.save(product);
        redirectAttributes.addFlashAttribute("success", "商品添加成功！");
        return "redirect:/product/list";
    }

    /**
     * 编辑商品页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable("id") Integer id, Model model) {
        Product product = productService.findByIdWithCategory(id);
        if (product == null) {
            return "redirect:/product/list";
        }
        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        model.addAttribute("title", "编辑商品 - 智慧商品信息管理系统");
        return "product/edit";
    }

    /**
     * 编辑商品处理
     */
    @PostMapping("/edit")
    public String edit(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        log.info("====== 编辑商品：id={}, name={}, price={}, catId={} ======",
                product.getId(), product.getName(), product.getPrice(), product.getCatId());

        productService.update(product);
        redirectAttributes.addFlashAttribute("success", "商品更新成功！");
        return "redirect:/product/list";
    }

    /**
     * 删除商品
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        log.info("====== 删除商品：id={} ======", id);
        productService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "商品删除成功！");
        return "redirect:/product/list";
    }

    /**
     * 商品详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Integer id, Model model) {
        Product product = productService.findByIdWithCategory(id);
        if (product == null) {
            return "redirect:/product/list";
        }
        model.addAttribute("product", product);
        model.addAttribute("title", "商品详情 - 智慧商品信息管理系统");
        return "product/detail";
    }
}