package com.example.rubikbe.controller;

import com.example.rubikbe.model.PLL;
import com.example.rubikbe.service.PLLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pll")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"})
public class PLLController {
    
    @Autowired
    private PLLService pllService;
    
    @GetMapping
    public ResponseEntity<List<PLL>> getAllPLL() {
        return ResponseEntity.ok(pllService.getAllPLL());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PLL> getPLLById(@PathVariable Long id) {
        return pllService.getPLLById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<PLL>> getPLLByType(@PathVariable String type) {
        return ResponseEntity.ok(pllService.getPLLByType(type));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<PLL>> searchPLL(@RequestParam String name) {
        return ResponseEntity.ok(pllService.searchPLLByName(name));
    }
    
    @PostMapping
    public ResponseEntity<PLL> createPLL(@RequestBody PLL pll) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pllService.createPLL(pll));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PLL> updatePLL(@PathVariable Long id, @RequestBody PLL pll) {
        try {
            return ResponseEntity.ok(pllService.updatePLL(id, pll));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePLL(@PathVariable Long id) {
        pllService.deletePLL(id);
        return ResponseEntity.noContent().build();
    }
}
