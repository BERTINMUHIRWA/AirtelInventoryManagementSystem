package com.B8.Inventory.Management.System.controller;

import com.B8.Inventory.Management.System.model.Asset;
import com.B8.Inventory.Management.System.service.AssetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/assets")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @GetMapping
    public String listAssets(Model model) {
        model.addAttribute("assets", assetService.getAllAssets());
        return "assets/list";
    }

    @GetMapping("/add")
    public String addAssetForm(Model model) {
        model.addAttribute("asset", new Asset());
        return "assets/add";
    }

    @PostMapping("/add")
    public String saveAsset(@ModelAttribute Asset asset) {
        assetService.saveAsset(asset);
        return "redirect:/assets";
    }

    @GetMapping("/edit/{id}")
    public String editAssetForm(@PathVariable Long id, Model model) {
        model.addAttribute("asset", assetService.getAssetById(id));
        return "assets/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateAsset(@PathVariable Long id, @ModelAttribute Asset asset) {
        asset.setId(id);
        assetService.saveAsset(asset);
        return "redirect:/assets";
    }

    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
        return "redirect:/assets";
    }
}
