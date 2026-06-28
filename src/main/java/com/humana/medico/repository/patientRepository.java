package com.humana.medico.repository;

import com.humana.medico.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface patientRepository extends JpaRepository<Patient, Long> {

}
