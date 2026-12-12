package com.spring.digitaltimecapsule.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.digitaltimecapsule.model.DigitalTimeCapsule;
import com.spring.digitaltimecapsule.repo.DigitalTimeCapsuleRepo;


@Service
public class DigitalTimeCapsuleServiceImpl implements DigitalTimeCapsuleService{

	@Autowired
	DigitalTimeCapsuleRepo digitalTimeCapsuleRepo;
	
	@Override
	public DigitalTimeCapsule createCapsule(DigitalTimeCapsule digitalTimeCapsule) {
		return digitalTimeCapsuleRepo.save(digitalTimeCapsule); //Insertion
	}

	
	@Override
	public List<DigitalTimeCapsule> getAllCapsules() {

	    System.out.println("GET ALL CAPSULES CALLED");

	    List<DigitalTimeCapsule> capsules = digitalTimeCapsuleRepo.findAll();

	    System.out.println("Total records: " + capsules.size());

	    return capsules;
	}

	@Override
	public DigitalTimeCapsule getCapsuleById(Long id) {
		return digitalTimeCapsuleRepo.findById(id).get();
	}

	@Override
	public List<DigitalTimeCapsule> getCapsuleByCategory(String category) {
	    return digitalTimeCapsuleRepo.findByCategory(category);
	}

	@Override
	public DigitalTimeCapsule unlockCapsule(Long id) {

	    DigitalTimeCapsule capsule = digitalTimeCapsuleRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Capsule not found"));

	    if (LocalDateTime.now().isBefore(capsule.getUnlockDate())) {
	        throw new RuntimeException("Capsule is not ready to unlock yet!");
	    }

	    capsule.setStatus("UNLOCKED");

	    return digitalTimeCapsuleRepo.save(capsule);
	}

	@Override
	public DigitalTimeCapsule updateCapsule(DigitalTimeCapsule digitalTimeCapsule, Long id) {

	    DigitalTimeCapsule existingCapsule = digitalTimeCapsuleRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Capsule not found"));

	    existingCapsule.setTitle(digitalTimeCapsule.getTitle());
	    existingCapsule.setSenderName(digitalTimeCapsule.getSenderName());
	    existingCapsule.setMessage(digitalTimeCapsule.getMessage());
	    existingCapsule.setUnlockDate(digitalTimeCapsule.getUnlockDate());
	    existingCapsule.setCategory(digitalTimeCapsule.getCategory());

	    return digitalTimeCapsuleRepo.save(existingCapsule);
	}

	@Override
	public void deleteCapsule(Long id) {

	    DigitalTimeCapsule capsule = digitalTimeCapsuleRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Capsule not found"));

	    digitalTimeCapsuleRepo.delete(capsule);
	}

}
