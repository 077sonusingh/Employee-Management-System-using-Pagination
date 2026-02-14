package com.nt.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nt.model.Employee;
import com.nt.service.IEmployeeService;


@Controller
public class EmployeeOperationController {
	
	@Autowired
	private IEmployeeService service;
	
	@GetMapping("/")
	public String showHome() {
		return "home";
	}
	
	@GetMapping("/emp_add")
	public String ShowFormforSaveEmployee(@ModelAttribute("emp") Employee emp) {
		
		return "register_employee";
	}
	
	@PostMapping("/emp_add")
	public String saveEmployee(
	        @ModelAttribute("emp") Employee emp,
	        Model model) {
		Iterable<Employee> itemps = service.getAllEmployee();
	    String msg = service.registerEmployee(emp);
	    System.out.println(msg);

	    model.addAttribute("resultMsg", msg);
	    model.addAttribute("empsList", itemps);
	    return "result";
	}
	
//	@GetMapping("/emp_report")
//	public String showEmployeeReport(Map<String,Object> map) {
//		Iterable<Employee> itemps = service.getAllEmployee();
//		map.put("empsList", itemps);
//		
//		return "show_employee_report";
//	}
	
//	@GetMapping("/emp_delete")
//	public String deleteEmployee(@RequestParam("no") Integer id,
//	                             Map<String,Object> map) {
//
//	    service.deleteEmployeeById(id);
//
//	    Iterable<Employee> list = service.getAllEmployee();
//	    map.put("empsList", list);
//
//	    return "show_employee_report";
//	}
	
	
	@GetMapping("/emp_delete")
	public String deleteEmployee(@RequestParam("no") Integer id) {

	    service.deleteEmployeeById(id);

	    return "redirect:emp_report";
	}

	
	@GetMapping("/emp_edit")
	public String showEditForm(@RequestParam("no") Integer id,
	                           @ModelAttribute("emp") Employee emp,
	                           Model model) {

	    Employee employee = service.getEmployeeById(id);

	    if(employee == null){
	        model.addAttribute("resultMsg", "Employee not found for editing");
	        return "result";
	    }

	    emp.setEmpNo(employee.getEmpNo());
	    emp.setEname(employee.getEname());
	    emp.setJob(employee.getJob());
	    emp.setSal(employee.getSal());
	    emp.setDeptno(employee.getDeptno());

	    return "register_employee";
	}


	@GetMapping("/emp_report")
	public String showEmployeeReport(@PageableDefault(page=0,size=3,sort="job",direction=Sort.Direction.ASC) Pageable pageable, Map<String,Object> map) {
		Page<Employee> page = service.getEmployeesReportDataByPage(pageable);
		
		map.put("empsData", page);
		
		return "show_employee_report";
	}

}
