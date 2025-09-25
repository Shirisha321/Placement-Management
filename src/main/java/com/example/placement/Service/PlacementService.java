package com.example.placement.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.placement.Entity.Placement;
import com.example.placement.Repository.PlacementRepo;

@Service
public class PlacementService {

    @Autowired
    private PlacementRepo prepo;

    // CREATE - Add new placement
    public Placement addPlacement(Placement p) {
        return prepo.save(p);
    }

    // READ - Get all placements
    public List<Placement> getPlacements() {
        return prepo.findAll();
    }

    // READ - Get placement by ID
    public Optional<Placement> getPlacementById(Long id) {
        return prepo.findById(id);
    }

    // UPDATE - Update placement details safely
    public Placement updatePlacement(Placement p) {
        if (p.getId() == null) {
            throw new IllegalArgumentException("Placement ID must not be null");
        }

        Optional<Placement> existingOpt = prepo.findById(p.getId());
        if (existingOpt.isPresent()) {
            Placement existing = existingOpt.get();
            existing.setName(p.getName());
            existing.setQualification(p.getQualification());
            existing.setYear(p.getYear());
            return prepo.save(existing);
        } else {
            return null; // or throw exception if you prefer
        }
    }

    // DELETE - Delete placement by ID
    public void deletePlacement(Long id) {
        if (prepo.existsById(id)) {
            prepo.deleteById(id);
        }
    }
}
