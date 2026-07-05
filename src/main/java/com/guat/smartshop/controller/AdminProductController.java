package com.guat.smartshop.controller;

import com.github.pagehelper.PageInfo;
import com.guat.smartshop.dto.ProductSearchDTO;
import com.guat.smartshop.entity.Category;
import com.guat.smartshop.entity.Product;
import com.guat.smartshop.service.CategoryService;
import com.guat.smartshop.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

/**
 * 管理员产品管理控制器
 * - 只有 ROLE_admin 可以访问
 * - 提供产品列表、详情、新增、编辑、删除功能
 */
@Controller
@RequestMapping("/admin/product")
public class AdminProductController {

    private static final Logger log = LoggerFactory.getLogger(AdminProductController.class);

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    /**
     * 产品列表 - 支持多条件动态组合查询 + 分页
     */
    @GetMapping("/list")
    public String list(@ModelAttribute ProductSearchDTO searchDTO, Model model) {
        log.info("====== 管理员产品列表查询：name={}, catId={}, minPrice={}, maxPrice={}, pageNum={}, pageSize={} ======",
                searchDTO.getName(), searchDTO.getCatId(), searchDTO.getMinPrice(),
                searchDTO.getMaxPrice(), searchDTO.getPageNum(), searchDTO.getPageSize());

        PageInfo<Product> pageInfo = productService.searchByConditions(searchDTO);
        List<Category> categories = categoryService.findAll();

        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("products", pageInfo.getList());
        model.addAttribute("categories", categories);
        model.addAttribute("searchDTO", searchDTO);
        model.addAttribute("title", "产品管理 - 智慧商品信息管理系统");

        return "admin/product/list";
    }

    /**
     * 新增产品页面
     */
    @GetMapping("/add")
    public String addPage(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categories);
        model.addAttribute("title", "新增产品 - 智慧商品信息管理系统");
        return "admin/product/add";
    }

    /**
     * 新增产品处理
     */
    @PostMapping("/add")
    public String add(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        log.info("====== 管理员新增产品：name={}, price={}, catId={} ======",
                product.getName(), product.getPrice(), product.getCatId());

        if (product.getReleaseDate() == null) {
            product.setReleaseDate(LocalDate.now());
        }

        productService.save(product);
        redirectAttributes.addFlashAttribute("success", "产品添加成功！");
        return "redirect:/admin/product/list";
    }

    /**
     * 编辑产品页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable("id") Integer id, Model model) {
        Product product = productService.findByIdWithCategory(id);
        if (product == null) {
            return "redirect:/admin/product/list";
        }
        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        model.addAttribute("title", "编辑产品 - 智慧商品信息管理系统");
        return "admin/product/edit";
    }

    /**
     * 编辑产品处理
     */
    @PostMapping("/edit")
    public String edit(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        log.info("====== 管理员编辑产品：id={}, name={}, price={}, catId={} ======",
                product.getId(), product.getName(), product.getPrice(), product.getCatId());

        productService.update(product);
        redirectAttributes.addFlashAttribute("success", "产品更新成功！");
        return "redirect:/admin/product/list";
    }

    /**
     * 删除产品
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        log.info("====== 管理员删除产品：id={} ======", id);
        productService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "产品删除成功！");
        return "redirect:/admin/product/list";
    }

    /**
     * 产品详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Integer id, Model model) {
        Product product = productService.findByIdWithCategory(id);
        if (product == null) {
            return "redirect:/admin/product/list";
        }
        model.addAttribute("product", product);
        model.addAttribute("title", "产品详情 - 智慧商品信息管理系统");
        return "admin/product/detail";
    }
}
