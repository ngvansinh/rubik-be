package com.example.rubikbe.service;

import com.example.rubikbe.model.PLL;
import com.example.rubikbe.repository.PLLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PLLService {
    
    @Autowired
    private PLLRepository pllRepository;
    
    public List<PLL> getAllPLL() {
        return pllRepository.findAll();
    }
    
    public Optional<PLL> getPLLById(Long id) {
        return pllRepository.findById(id);
    }
    
    public List<PLL> getPLLByType(String type) {
        return pllRepository.findByType(type);
    }
    
    public List<PLL> searchPLLByName(String name) {
        return pllRepository.findByNameContainingIgnoreCase(name);
    }
    
    public PLL createPLL(PLL pll) {
        return pllRepository.save(pll);
    }
    
    public PLL updatePLL(Long id, PLL pllDetails) {
        PLL pll = pllRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PLL not found with id: " + id));
        
        pll.setName(pllDetails.getName());
        pll.setType(pllDetails.getType());
        pll.setAlgorithm(pllDetails.getAlgorithm());
        pll.setImage(pllDetails.getImage());
        pll.setDescription(pllDetails.getDescription());
        
        return pllRepository.save(pll);
    }
    
    public void deletePLL(Long id) {
        pllRepository.deleteById(id);
    }
}
