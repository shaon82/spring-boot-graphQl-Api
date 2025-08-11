package com.unisoft.graphQl.resolver;

import com.unisoft.graphQl.model.Employee;
import com.unisoft.graphQl.service.EmployeeService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;


@Controller
public class QueryResolver{


    private final EmployeeService employeeService;

    public QueryResolver(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @QueryMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @QueryMapping
    public Employee getEmployeeById(@Argument Integer id) {
        return employeeService.getEmployeeById(id);
    }
}
