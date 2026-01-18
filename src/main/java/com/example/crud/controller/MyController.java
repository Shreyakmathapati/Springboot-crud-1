package com.example.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.crud.entity.Employee;
import com.example.crud.repository.EmployeeRepository;



@Controller
public class MyController {
	
	@Autowired
	EmployeeRepository repository;
	
	@GetMapping({"/","/main"})
	public String loadmain() {
		return  "main.html";
	}
	@GetMapping("/add")
	public String loadadd() {
		return  "add.html";
	}
	@PostMapping("/add")
	public String add(Employee employee,RedirectAttributes attributes) {
		repository.save(employee);
		attributes.addFlashAttribute("message","Record  Added Success");
		return "redirect:/main";
	}
	@GetMapping("/manage")
	public String View(ModelMap map) {
		List<Employee> list=repository.findAll();
		map.put("list", list);
		return  "View.html";
	}
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Integer id,RedirectAttributes attributes) {
		repository.deleteById(id);
		attributes.addFlashAttribute("message","records r deleted");
		return "redirect:/manage";
		
		
	}
	
	@GetMapping("/edit/{id}")
	public String delete(@PathVariable Integer id,ModelMap map) {
		Employee employee=repository.findById(id).get();
		map.put("employee", employee);
		return "edit";	
		
	}
	@PostMapping("/update")
	public String update(@ModelAttribute  Employee employee,RedirectAttributes attributes) {
		repository.save(employee);
		attributes.addFlashAttribute("message","Record  updated Success");
		return "redirect:/manage";
	}
	
		
}

