package com.spring.digitaltimecapsule.service;

import java.util.List;

import com.spring.digitaltimecapsule.model.DigitalTimeCapsule;

public interface DigitalTimeCapsuleService {
	
	//create a capsule
	 public abstract DigitalTimeCapsule createCapsule(DigitalTimeCapsule digitalTimeCapsule);
	
	//get all capsules
	public abstract List<DigitalTimeCapsule> getAllCapsules();
	
	//get capsule By id
	public abstract DigitalTimeCapsule getCapsuleById(Long Id);	
	
	//get capsule by category
	public abstract List<DigitalTimeCapsule> getCapsuleByCategory(String category);
	
	
	// unlock capsule
	public abstract DigitalTimeCapsule unlockCapsule(Long id);
		
	//update capsule
	public abstract DigitalTimeCapsule updateCapsule(DigitalTimeCapsule digitalTimeCapsule,Long id);
	
	//delete capsule
	public abstract void deleteCapsule(Long id);

}
