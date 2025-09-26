package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DemoController {

	@ResponseBody
	@RequestMapping("/hi")
	public String hi() {
		System.out.println("hi requested by client");
		return "Hi From Spring Boot";
	}
	@ResponseBody
	@RequestMapping("/hello")
	public String hello() {
		System.out.println("hello requested by client");
		return "Hello from spring boot";
	}
	@ResponseBody
	@RequestMapping("/hru")
	public String hru() {
		return "I'm Super!.......";
	}
	@ResponseBody
	@RequestMapping("/add")
	public String add(@RequestParam int num1, @RequestParam int num2) {
		int sum = num1 +num2 ;
		return "Result: " + sum;
	}
	
	
	
	
	
	
}
