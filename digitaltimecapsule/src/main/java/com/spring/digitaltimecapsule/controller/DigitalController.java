package com.spring.digitaltimecapsule.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.digitaltimecapsule.model.DigitalTimeCapsule;
import com.spring.digitaltimecapsule.service.DigitalTimeCapsuleService;


//http://localhost:1626/capsule/
@RestController
@RequestMapping("/capsule")
public class DigitalController {
	
	//http://localhost:1626/capsule/getCapsules
	@GetMapping("/getCapsules")
	public List<DigitalTimeCapsule> getAllCapsules(){
		return digitalTimeCapsuleService.getAllCapsules();
	}
	
	@Autowired
	public DigitalTimeCapsuleService digitalTimeCapsuleService;
	
	
	@GetMapping("/hello")
	String hello() {
		return "Spring Boot is Simple";
	}
	
	//http://localhost:1626/capsule/getCapsule/3
	@GetMapping("/getCapsule/{id}")
	public DigitalTimeCapsule getCapsuleById(@PathVariable Long id) {
		return digitalTimeCapsuleService.getCapsuleById(id);
	}
	
	
	 //http://localhost:1626/capsule/getCapsule/cat/MEMORIES
	@GetMapping("/getCapsule/cat/{category}")
	public List<DigitalTimeCapsule> getCapsuleByCategory(@PathVariable String category) {
		return digitalTimeCapsuleService.getCapsuleByCategory(category);
	}
	
	//http://localhost:1626/capsule/create
	@PostMapping("/create")
	public DigitalTimeCapsule createCapsule(@RequestBody DigitalTimeCapsule digitalTimeCapsule) {
		return digitalTimeCapsuleService.createCapsule(digitalTimeCapsule);
	}
	
	
	//http://localhost:1626/capsule/unlock/4
	@PutMapping("/unlock/{id}")
	public DigitalTimeCapsule unlockCapsule(@PathVariable Long id) {
	    return digitalTimeCapsuleService.unlockCapsule(id);
	}
	
	
	//http://localhost:1626/capsule/update/3
	@PutMapping("/update/{id}")
	public DigitalTimeCapsule updateCapsule(
	        @RequestBody DigitalTimeCapsule digitalTimeCapsule,
	        @PathVariable Long id) {

	    return digitalTimeCapsuleService.updateCapsule(digitalTimeCapsule, id);
	}
	
	//http://localhost:1626/capsule/delete/5
	@DeleteMapping("/delete/{id}")
	public String deleteCapsule(@PathVariable Long id) {

	    digitalTimeCapsuleService.deleteCapsule(id);

	    return "Capsule deleted successfully!";
	}
}
