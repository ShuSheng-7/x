package com.guat.smartshop.controller;

import com.guat.smartshop.entity.OperationLog;
import com.guat.smartshop.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/log")
public class LogController {
    @Autowired
    private OperationLogService operationLogService;

    @GetMapping("/list")
    public String list(Model model) {
        List<OperationLog> logs = operationLogService.findAll();
        model.addAttribute("logs", logs);
        return "log/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        operationLogService.deleteById(id);
        ra.addFlashAttribute("success", "日志删除成功！");
        return "redirect:/log/list";
    }
}
