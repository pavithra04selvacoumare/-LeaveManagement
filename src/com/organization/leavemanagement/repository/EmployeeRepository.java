package com.organization.leavemanagement.repository;

import com.organization.leavemanagement.exception.EmployeeNotFoundException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRecord;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * DATA STORAGE JUSTIFICATION:
 * We use HashMap<String, Employee> instead of ArrayList<Employee> because:
 * - HashMap gives O(1) average time complexity for lookup by employeeId
 * - ArrayList would require O(n) linear search to find an employee by ID
 * - In an enterprise system with thousands of employees, O(1) is far superior
 * - employeeId is a unique key — perfect fit for HashMap's key-value structure
 */
public class EmployeeRepository {
    // HashMap for O(1) employee lookup by employeeId
    private Map<String, Employee> employeeMap = new HashMap<>();

    // ArrayList to store all approved leave records
    private List<LeaveRecord> leaveRecords = new ArrayList<>();

    // Add employee to repository
    public void addEmployee(Employee employee) {
        employeeMap.put(employee.getEmployeeId(), employee);
    }

    // Find employee by ID — throws exception if not found
    public Employee findById(String employeeId) {
        Employee employee = employeeMap.get(employeeId);
        if (employee == null) {
            throw new EmployeeNotFoundException(
                    "Employee with ID '" + employeeId + "' does not exist.");
        }
        return employee;
    }

    // Save an approved leave record
    public void saveLeaveRecord(LeaveRecord record) {
        leaveRecords.add(record);
    }

    // Get all leave records for a specific employee
    public List<LeaveRecord> getLeaveRecordsByEmployee(String employeeId) {
        List<LeaveRecord> result = new ArrayList<>();
        for (LeaveRecord record : leaveRecords) {
            if (record.getEmployeeId().equals(employeeId)) {
                result.add(record);
            }
        }
        return result;
    }

    // Get all leave records
    public List<LeaveRecord> getAllLeaveRecords() {
        return leaveRecords;
    }
}
