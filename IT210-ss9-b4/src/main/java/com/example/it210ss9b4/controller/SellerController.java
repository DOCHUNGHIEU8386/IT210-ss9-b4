package com.example.it210ss9b4.controller;


import model.SellerForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("sellerForm")
public class SellerController {

    // Khởi tạo object lưu trong session
    @ModelAttribute("sellerForm")
    public SellerForm createForm() {
        return new SellerForm();
    }

    // ===== STEP 1 =====
    @GetMapping("/step-1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step-2")
    public String handleStep1(@ModelAttribute("sellerForm") SellerForm form) {
        return "step2";
    }

    // ===== STEP 2 =====
    @PostMapping("/step-3")
    public String handleStep2(@ModelAttribute("sellerForm") SellerForm form) {
        return "step3";
    }

    // ===== STEP 3 =====
    @PostMapping("/finish")
    public String finish(
            @ModelAttribute("sellerForm") SellerForm form,
            SessionStatus status
    ) {

        // ===== LƯU DATABASE (giả lập) =====
        System.out.println("Saving seller:");
        System.out.println(form.getFullName());
        System.out.println(form.getEmail());
        System.out.println(form.getShopName());
        System.out.println(form.getDescription());

        // ===== DỌN SESSION (CỰC KỲ QUAN TRỌNG) =====
        status.setComplete();

        return "success";
    }
}