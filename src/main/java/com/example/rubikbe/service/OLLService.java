package com.example.rubikbe.service;

import com.example.rubikbe.model.OLL;
import com.example.rubikbe.repository.OLLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OLLService {
    
    @Autowired
    private OLLRepository ollRepository;
    
    public List<OLL> getAllOLL() {
        return ollRepository.findAll();
    }
    
    public Optional<OLL> getOLLById(Long id) {
        return ollRepository.findById(id);
    }
    
    public List<OLL> getOLLByType(String type) {
        return ollRepository.findByType(type);
    }
    
    public List<OLL> searchOLLByName(String name) {
        return ollRepository.findByNameContainingIgnoreCase(name);
    }
    
    public OLL createOLL(OLL oll) {
        return ollRepository.save(oll);
    }
    
    public OLL updateOLL(Long id, OLL ollDetails) {
        OLL oll = ollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OLL not found with id: " + id));
        
        oll.setName(ollDetails.getName());
        oll.setType(ollDetails.getType());
        oll.setAlgorithm(ollDetails.getAlgorithm());
        oll.setImage(ollDetails.getImage());
        oll.setDescription(ollDetails.getDescription());
        
        return ollRepository.save(oll);
    }
    
    public void deleteOLL(Long id) {
        ollRepository.deleteById(id);
    }
}
