package com.hospital.billing.config;

import com.hospital.billing.model.Tariff;
import com.hospital.billing.repository.TariffRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(TariffRepository tariffRepository) {
        return args -> {
            // Add sample tariffs if none exist
            if (tariffRepository.count() == 0) {
                Tariff generalMedicine = new Tariff();
                generalMedicine.setDepartmentId(1L);
                generalMedicine.setSpecializationId(1L);
                generalMedicine.setConsultationFee(new BigDecimal("500.00"));
                tariffRepository.save(generalMedicine);

                Tariff cardiology = new Tariff();
                cardiology.setDepartmentId(2L);
                cardiology.setSpecializationId(2L);
                cardiology.setConsultationFee(new BigDecimal("1000.00"));
                tariffRepository.save(cardiology);

                Tariff orthopedics = new Tariff();
                orthopedics.setDepartmentId(3L);
                orthopedics.setSpecializationId(3L);
                orthopedics.setConsultationFee(new BigDecimal("800.00"));
                tariffRepository.save(orthopedics);

                System.out.println("Sample tariffs initialized");
            }
        };
    }
}
