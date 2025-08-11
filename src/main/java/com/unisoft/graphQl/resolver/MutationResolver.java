package com.unisoft.graphQl.resolver;

import com.unisoft.graphQl.model.Employee;
import com.unisoft.graphQl.service.EmployeeService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;


@Controller
public class MutationResolver {

    private final EmployeeService employeeService;

    public MutationResolver(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }



    @MutationMapping
    public Employee addEmployee(@Argument String name, @Argument String department, @Argument String designation, @Argument String email) {
        System.out.println("calling add employee");
        Employee employee = new Employee();
        employee.setName(name);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setEmail(email);
        return employeeService.saveEmployee(employee);
    }

    @MutationMapping
    public Employee updateEmployee(@Argument Integer id, @Argument String name, @Argument String department, @Argument String designation, @Argument String email) {
        Employee employee = employeeService.getEmployeeById(id);
        if (employee != null) {
            employee.setName(name);
            employee.setDepartment(department);
            employee.setDesignation(designation);
            employee.setEmail(email);
            return employeeService.saveEmployee(employee);
        }
        return null;
    }

    @MutationMapping
    public boolean deleteEmployee(@Argument Integer id) {
        Employee employee = employeeService.getEmployeeById(id);
        if (employee != null) {
            employeeService.deleteEmployee(id);
            return true;
        }
        return false;
    }
}
