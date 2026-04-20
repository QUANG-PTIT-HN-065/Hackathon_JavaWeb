package com.restaurant.cntt1_tranminhquang_laptopmanage_010.controller;

import com.restaurant.cntt1_tranminhquang_laptopmanage_010.models.Laptops;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequestMapping
@Controller
@EnableWebMvc
public class LaptopController {

    Long currentId = 1L;

    List<Laptops> laptopsList = new ArrayList<>(
            Arrays.asList(
                    new Laptops(1L, "Macbook Pro M3", "APPle", 39000000.00, 15, ""),
                    new Laptops(2L, "Vivtus 16", "HP", 29000000.00, 3, ""),
                    new Laptops(3L, "ThinkPab T14 Gen 4", "Leveno", 49000000.00, 12, ""),
                    new Laptops(4L, "Dell XPS 15 9530", "Dell", 34000000.00, 11, "")
            )
    );

    @GetMapping
    public String Home(Model model) {
        model.addAttribute("laptopsList", laptopsList);
        return "home";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        laptopsList.removeIf(l -> l.getId().equals(id));
        return "redirect:/home";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Laptops edit = laptopsList.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("edit", edit);
        return "form";
    }

    @GetMapping("/create/")
    public String createForm(Model model) {
        model.addAttribute("laptops", new Laptops());
        return "Form";
    }


    @PostMapping("/save/")
        public String save(@Valid @ModelAttribute("laptops") Laptops laptops,
                           BindingResult result,
                           @RequestParam("file") MultipartFile file) {

            if (result.hasErrors()) {
                return "Form";
            }

            if (!file.isEmpty()) {
                try {
                    String fileName = file.getOriginalFilename();
                    file.transferTo(new File("uploads/" + fileName));
                    laptops.setImg(fileName);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            if (laptops.getId() != null) {
                laptopsList.removeIf(g -> g.getId().equals(laptops.getId()));
                laptopsList.add(laptops);
            } else {
                laptops.setId(currentId++);
                laptopsList.add(laptops);
            }

            return "redirect:/home";
        }
}
