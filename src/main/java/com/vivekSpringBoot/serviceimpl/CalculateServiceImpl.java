package com.vivekSpringBoot.serviceimpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.vivekSpringBoot.service.CalculateService;

@Component
public class CalculateServiceImpl implements CalculateService {

	private static final Logger logger = LoggerFactory.getLogger(CalculateServiceImpl.class);
	
	@Override
	public int sum(int a, int b) throws ArithmeticException {
	
		logger.info("sum method has started");
		
		if(a==0 && b==0) {
			
			throw new ArithmeticException("both variables must not be zero");
		}
		
		int result = a+b;
		
		return result;
	}

	@Override
	public int subtract(int a, int b) throws ArithmeticException {
		
		if(a==0 && b==0) {
			throw new ArithmeticException("both variables must not be zero");
		}
		
		int result = a-b;
		
		return result;
	}

	@Override
	public int multiply(int a, int b) throws ArithmeticException {
		
		if(a==0 && b==0) {
			throw new ArithmeticException("both variables must not be zero");
		}
		
		int result = a*b;
		
		return result;
	}

	@Override
	public int division(int a, int b) throws ArithmeticException{
	
		logger.info("division method has started");
		
		if(a==0 && b==0) {
			throw new ArithmeticException("both variables must not be zero");
		}
		
		if(b==0) {
			throw new ArithmeticException("denominator must not be zero");
		}
		
		int result = a/b;
		
		return result;
	}



}
