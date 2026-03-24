package com.hospital.billing.service;

import com.hospital.billing.exception.DuplicateResourceException;
import com.hospital.billing.exception.ResourceNotFoundException;
import com.hospital.billing.model.Tariff;
import com.hospital.billing.repository.TariffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TariffService {

    @Autowired
    private TariffRepository tariffRepository;

    public Tariff addTariff(Tariff tariff) {
        // Check if tariff already exists for this department/specialization combination
        if (tariff.getDepartmentId() != null && tariff.getSpecializationId() != null) {
            Optional<Tariff> existing = tariffRepository
                    .findByDepartmentIdAndSpecializationId(tariff.getDepartmentId(), tariff.getSpecializationId());
            if (existing.isPresent()) {
                throw new DuplicateResourceException("Tariff already exists for this department and specialization");
            }
        }
        return tariffRepository.save(tariff);
    }

    public Tariff updateTariff(Long id, Tariff tariffDetails) {
        Tariff tariff = getTariffById(id);
        if (tariffDetails.getDepartmentId() != null) {
            tariff.setDepartmentId(tariffDetails.getDepartmentId());
        }
        if (tariffDetails.getSpecializationId() != null) {
            tariff.setSpecializationId(tariffDetails.getSpecializationId());
        }
        if (tariffDetails.getConsultationFee() != null) {
            tariff.setConsultationFee(tariffDetails.getConsultationFee());
        }
        return tariffRepository.save(tariff);
    }

    public Tariff getTariffById(Long id) {
        return tariffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tariff", id));
    }

    public List<Tariff> getAllTariffs() {
        return tariffRepository.findAll();
    }

    public List<Tariff> getTariffsByDepartmentId(Long departmentId) {
        return tariffRepository.findByDepartmentId(departmentId);
    }

    public List<Tariff> getTariffsBySpecializationId(Long specializationId) {
        return tariffRepository.findBySpecializationId(specializationId);
    }

    public void deleteTariff(Long id) {
        Tariff tariff = getTariffById(id);
        tariffRepository.delete(tariff);
    }
}