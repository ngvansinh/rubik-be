package com.example.rubikbe.controller;

import com.example.rubikbe.model.OLL;
import com.example.rubikbe.service.OLLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oll")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"})
public class OLLController {
    
    @Autowired
    private OLLService ollService;
    
    @GetMapping
    public ResponseEntity<List<OLL>> getAllOLL() {
        return ResponseEntity.ok(ollService.getAllOLL());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OLL> getOLLById(@PathVariable Long id) {
        return ollService.getOLLById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<OLL>> getOLLByType(@PathVariable String type) {
        return ResponseEntity.ok(ollService.getOLLByType(type));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<OLL>> searchOLL(@RequestParam String name) {
        return ResponseEntity.ok(ollService.searchOLLByName(name));
    }
    
    @PostMapping
    public ResponseEntity<OLL> createOLL(@RequestBody OLL oll) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ollService.createOLL(oll));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<OLL> updateOLL(@PathVariable Long id, @RequestBody OLL oll) {
        try {
            return ResponseEntity.ok(ollService.updateOLL(id, oll));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOLL(@PathVariable Long id) {
        ollService.deleteOLL(id);
        return ResponseEntity.noContent().build();
    }
}
