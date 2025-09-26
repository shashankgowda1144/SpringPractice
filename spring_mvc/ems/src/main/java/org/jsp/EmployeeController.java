package org.jsp;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EmployeeController {

	ArrayList<Employee> al = new ArrayList<>();
	
	@RequestMapping("/save")
	public String save(@RequestParam String name, @RequestParam String job, @RequestParam String sal) {
		
		Employee e = new Employee(0,name,job,sal);
		
//		et.begin();
//		em.persist(e);
//		et.commit();
		al.add(e);
		return "home.jsp";
	}
	
	@RequestMapping("/findall")
	public ModelAndView findAll() {
		
		ModelAndView mv = new ModelAndView();
		
		mv.setViewName("allemps.jsp");
		mv.addObject("al",al);
		
		return mv;
	}
}
