package com.example.placement.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.placement.Entity.Placement;
import com.example.placement.Service.PlacementService;

@RestController
@RequestMapping("/placements")
public class PlacementController {

    @Autowired
    private PlacementService pserv;

    // CREATE
    @PostMapping
    public ResponseEntity<Placement> addPlacement(@RequestBody Placement p) {
        Placement newPlacement = pserv.addPlacement(p);
        return new ResponseEntity<>(newPlacement, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public List<Placement> getPlacements() {
        return pserv.getPlacements();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Placement> getPlacementById(@PathVariable Long id) {
        Optional<Placement> placement = pserv.getPlacementById(id);
        return placement.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Placement> updatePlacement(@PathVariable Long id, @RequestBody Placement p) {
        try {
            p.setId(id); // ensure ID comes from path variable
            Placement updated = pserv.updatePlacement(p);
            if (updated != null) {
                return new ResponseEntity<>(updated, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // null ID or invalid
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlacement(@PathVariable Long id) {
        Optional<Placement> existing = pserv.getPlacementById(id);
        if (existing.isPresent()) {
            pserv.deletePlacement(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
