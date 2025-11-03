package com.springcalculator.spring_core_calculator;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.springcalculator.spring_core_calculator.config.AppConfig;
import com.springcalculator.spring_core_calculator.service.CalculatorService;

public class SpringCoreCalculatorApplication {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		CalculatorService calculator = context.getBean(CalculatorService.class);

		calculator.performOperations(12, 4);
	}

}
