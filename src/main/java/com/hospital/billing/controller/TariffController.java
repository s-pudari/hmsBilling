package com.hospital.billing.controller;

import com.hospital.billing.model.Tariff;
import com.hospital.billing.service.TariffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tariffs")
public class TariffController {

    @Autowired
    private TariffService tariffService;

    @PostMapping
    public ResponseEntity<Tariff> addTariff(@RequestBody Tariff tariff) {
        Tariff savedTariff = tariffService.addTariff(tariff);
        return new ResponseEntity<>(savedTariff, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Tariff>> getAllTariffs(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Long specializationId) {
        List<Tariff> tariffs;
        if (departmentId != null) {
            tariffs = tariffService.getTariffsByDepartmentId(departmentId);
        } else if (specializationId != null) {
            tariffs = tariffService.getTariffsBySpecializationId(specializationId);
        } else {
            tariffs = tariffService.getAllTariffs();
        }
        return ResponseEntity.ok(tariffs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tariff> getTariffById(@PathVariable Long id) {
        Tariff tariff = tariffService.getTariffById(id);
        return ResponseEntity.ok(tariff);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tariff> updateTariff(
            @PathVariable Long id,
            @RequestBody Tariff tariffDetails) {
        Tariff updatedTariff = tariffService.updateTariff(id, tariffDetails);
        return ResponseEntity.ok(updatedTariff);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTariff(@PathVariable Long id) {
        tariffService.deleteTariff(id);
        return ResponseEntity.noContent().build();
    }
}