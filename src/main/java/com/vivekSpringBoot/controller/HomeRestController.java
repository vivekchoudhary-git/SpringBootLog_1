package com.vivekSpringBoot.controller;

// refer Engineering Digest Youtube channel video (Mastering Logging in Spring Boot: A Complete Guide, from Logback to SLF4J) to study about logs

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vivekSpringBoot.service.CalculateService;
import com.vivekSpringBoot.serviceimpl.CalculateServiceImpl;

@RestController
@RequestMapping("/calculate")
public class HomeRestController {

	@Autowired
	private CalculateService calculateService;
	
	private static final Logger logger = LoggerFactory.getLogger(HomeRestController.class);
	
	@GetMapping("/sum")
	public ResponseEntity<Object> doAddition(@RequestParam(name = "n1") int n1,@RequestParam(name = "n2") int n2) {
		
		logger.info("doAddition method has started");
		
		int sum=0;
		try {
			 sum = calculateService.sum(n1, n2);
		} catch (Exception e) {
			logger.error("error occured"+e);
			e.printStackTrace();
		}
		
		
		return new ResponseEntity<Object>(sum,HttpStatus.OK);
	}
	
	@GetMapping("/div")
	public ResponseEntity<Object> doDivision(@RequestParam(name = "n1") int n1,@RequestParam(name = "n2") int n2) {
		
		logger.info("doDivision method has started");
		
		int sum=0;
		try {
			sum = calculateService.division(n1, n2);	
		} catch (Exception e) {
			logger.error("error occured"+e);
			e.printStackTrace();
		}
		
		return new ResponseEntity<Object>(sum,HttpStatus.OK);
	}
	
}
