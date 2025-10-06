package com.eduardsystems.restapi.repository;

import com.eduardsystems.restapi.entity.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository extends MongoRepository<Employee, String> {
}
