package com.spring.digitaltimecapsule.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.digitaltimecapsule.model.DigitalTimeCapsule;

@Repository
public interface DigitalTimeCapsuleRepo extends JpaRepository <DigitalTimeCapsule,Long>{

	   public abstract List<DigitalTimeCapsule> findByCategory(String category);

}
