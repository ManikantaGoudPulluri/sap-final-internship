package com.example.sap.api;

import com.example.sap.model.Material;
import com.example.sap.service.SapMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api") // base path for all endpoints in this controller
@CrossOrigin(origins = "http://localhost:5174") // allow your Vite dev server
public class MaterialController {

    private final SapMaterialService materialService;

    @Autowired
    public MaterialController(SapMaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping(value = "/materials", produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<Material> getMaterials() {
        // returns Flux<Material> that React can consume
        return materialService.fetchMaterials();
    }
}
