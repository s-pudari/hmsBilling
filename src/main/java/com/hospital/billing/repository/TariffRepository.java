package com.hospital.billing.repository;

import com.hospital.billing.model.Tariff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TariffRepository extends JpaRepository<Tariff, Long> {
    List<Tariff> findByDepartmentId(Long departmentId);
    List<Tariff> findBySpecializationId(Long specializationId);
    Optional<Tariff> findByDepartmentIdAndSpecializationId(Long departmentId, Long specializationId);
}