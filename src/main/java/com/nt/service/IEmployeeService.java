package com.nt.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nt.model.Employee;

public interface IEmployeeService {
	public String registerEmployee(Employee emp);
	public Iterable<Employee> getAllEmployee();
	
	public void deleteEmployeeById(Integer id);
	public Employee getEmployeeById(Integer id);
	
	public Page<Employee> getEmployeesReportDataByPage(Pageable pageble);

}
