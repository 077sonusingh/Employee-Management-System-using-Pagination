package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nt.model.Employee;
import com.nt.repo.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements IEmployeeService {
	
	@Autowired
	private EmployeeRepository repo;

	@Override
	public String registerEmployee(Employee emp) {
		
		return "Employee is saved with id value " + repo.save(emp).getEmpNo();
	}

	@Override
	public Iterable<Employee> getAllEmployee() {
		return repo.findAll();
	}
	
	@Override
	public void deleteEmployeeById(Integer id) {
	    repo.deleteById(id);
	}

	@Override
	public Employee getEmployeeById(Integer id) {
	    return repo.findById(id).orElseThrow(() -> 
	        new IllegalArgumentException("Invalid Employee Id"));
	}

	@Override
	public Page<Employee> getEmployeesReportDataByPage(Pageable pageble) {
		
		return repo.findAll(pageble);
	}


}
