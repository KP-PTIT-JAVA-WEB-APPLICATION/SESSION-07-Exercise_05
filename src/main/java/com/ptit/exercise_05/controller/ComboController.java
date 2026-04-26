package com.ptit.exercise_05.controller;

import com.ptit.exercise_05.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/merchant/combo")
public class ComboController {
    private static final List<Combo> comboList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Banner/";

    private static final List<String> availableFoods = Arrays.asList(
            "Gà rán", "Pizza", "Khoai tây chiên", "Coca Cola", "Burger"
    );

    @GetMapping("/add")
    public String showComboForm(Model model) {
        model.addAttribute("combo", new Combo());
        model.addAttribute("availableFoods", availableFoods);
        return "combo/combo-form";
    }

    @PostMapping("/save")
    public String saveCombo(@ModelAttribute("combo") Combo combo,
                            @RequestParam("bannerFile") MultipartFile file,
                            Model model) {
        if (combo.getItemList() == null || combo.getItemList().size() < 2) {
            model.addAttribute("error", "Lỗi: Combo phải bao gồm ít nhất 2 món ăn!");
            model.addAttribute("availableFoods", availableFoods);
            return "combo/combo-form";
        }

        // 2. Xử lý Upload file Banner
        if (!file.isEmpty()) {
            try {
                File directory = new File(UPLOAD_DIR);
                if (!directory.exists()) {
                    directory.mkdirs();
                }

                // Sinh tên file chống ghi đè
                String originalName = file.getOriginalFilename();
                String uniqueFileName = UUID.randomUUID().toString() + "_" + originalName;

                File destination = new File(UPLOAD_DIR + uniqueFileName);
                file.transferTo(destination);

                combo.setBannerPath(destination.getAbsolutePath());

            } catch (IOException e) {
                model.addAttribute("error", "Lỗi lưu file: " + e.getMessage());
                model.addAttribute("availableFoods", availableFoods);
                return "combo/combo-form";
            }
        }

        comboList.add(combo);

        System.out.println("=== COMBO VỪA TẠO ===");
        System.out.println("{");

        String comboName = combo.getComboName() != null ? combo.getComboName() : "";
        System.out.println("  \"comboName\": \"" + comboName + "\",");

        StringBuilder itemListStr = new StringBuilder("[");
        if (combo.getItemList() != null) {
            for (int i = 0; i < combo.getItemList().size(); i++) {
                itemListStr.append("\"").append(combo.getItemList().get(i)).append("\"");
                if (i < combo.getItemList().size() - 1) {
                    itemListStr.append(", ");
                }
            }
        }
        itemListStr.append("]");
        System.out.println("  \"itemList\": " + itemListStr.toString() + ",");

        String bannerPath = combo.getBannerPath() != null ? combo.getBannerPath().replace("\\", "\\\\") : "";
        System.out.println("  \"bannerPath\": \"" + bannerPath + "\"");

        System.out.println("}");
        System.out.println("================================");

        model.addAttribute("combo", combo);
        return "combo/combo-success";
    }
}