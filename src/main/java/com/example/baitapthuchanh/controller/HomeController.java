package com.example.baitapthuchanh.controller;

import com.example.baitapthuchanh.model.Item;
import com.example.baitapthuchanh.model.Registration;
import com.example.baitapthuchanh.service.ItemService;
import com.example.baitapthuchanh.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private RegistrationService registrationService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("items", itemService.getAll());
        return "index";
    }

    @GetMapping("/register/{id}")
    public String showRegisterForm(@PathVariable("id") int id, Model model) {
        Item item = itemService.getById(id);
        if (item == null) return "redirect:/";

        Registration registration = new Registration();
        registration.setItemId(id);
        registration.setItemName(item.getName());
        if ("LAB".equals(item.getType())) {
            registration.setQuantity(1);
        }

        model.addAttribute("registration", registration);
        model.addAttribute("item", item);
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@Valid @ModelAttribute("registration") Registration registration,
                                  BindingResult bindingResult,
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        
        Item item = itemService.getById(registration.getItemId());
        
        // Logic check: endDate > startDate
        if (registration.getStartDate() != null && registration.getEndDate() != null) {
            if (!registration.getEndDate().isAfter(registration.getStartDate())) {
                bindingResult.rejectValue("endDate", "error.registration", "Ngày trả phải sau ngày nhận");
            }
        }

        // Logic check: quantity <= stock
        if (item != null && registration.getQuantity() > item.getQuantity()) {
            bindingResult.rejectValue("quantity", "error.registration", "Số lượng vượt quá tồn kho (" + item.getQuantity() + ")");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("item", item);
            return "register";
        }

        registrationService.add(registration);
        redirectAttributes.addFlashAttribute("successMsg", "Đăng ký mượn " + item.getName() + " thành công!");
        return "redirect:/";
    }

    @GetMapping("/admin/requests")
    public String adminRequests(Model model) {
        model.addAttribute("requests", registrationService.getAll());
        return "admin/requests";
    }
}
