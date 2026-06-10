package com.organization.leavemanagement.service;
import com.organization.leavemanagement.exception.InsufficientLeaveBalanceException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRecord;
import com.organization.leavemanagement.model.LeaveRequest;
import com.organization.leavemanagement.repository.EmployeeRepository;
import com.organization.leavemanagement.util.ValidationUtil;

import java.util.List;

/*
 * SERVICE LAYER RULES (Enterprise):
 * - Must NOT print anything
 * - Must NOT catch exceptions
 * - Must throw exceptions upward to the main layer
 */
public class LeaveService {
    private EmployeeRepository repository;

    public LeaveService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void applyLeave(LeaveRequest request) {

        // Step 1: Validate all input fields
        ValidationUtil.validateString(request.getEmployeeId(), "Employee ID");
        ValidationUtil.validateString(request.getReason(), "Reason");
        ValidationUtil.validatePositiveNumber(request.getNumberOfDays(), "Number of days");
        ValidationUtil.validateLeaveType(request.getLeaveType().name());
        ValidationUtil.validateSickLeaveLimit(request.getLeaveType(), request.getNumberOfDays());

        // Step 2: Check employee exists (throws EmployeeNotFoundException if not)
        Employee employee = repository.findById(request.getEmployeeId());

        // Step 3: Check annual leave limit (max 20 days/year)
        ValidationUtil.validateAnnualLeaveLimit(
                employee.getTotalLeaveUsedThisYear(), request.getNumberOfDays());

        // Step 4: Check leave balance
        if (request.getNumberOfDays() > employee.getLeaveBalance()) {
            throw new InsufficientLeaveBalanceException(
                    "Insufficient leave balance for employee '" + employee.getName() +
                            "'. Requested: " + request.getNumberOfDays() +
                            ", Available: " + employee.getLeaveBalance());
        }

        // Step 5: Deduct balance and update annual usage
        employee.setLeaveBalance(employee.getLeaveBalance() - request.getNumberOfDays());
        employee.setTotalLeaveUsedThisYear(
                employee.getTotalLeaveUsedThisYear() + request.getNumberOfDays());

        // Step 6: Save leave record
        LeaveRecord record = new LeaveRecord(
                request.getEmployeeId(),
                request.getLeaveType(),
                request.getNumberOfDays(),
                request.getReason(),
                request.getRequestDate(),
                "APPROVED"
        );
        repository.saveLeaveRecord(record);
    }

    public Employee getEmployee(String employeeId) {
        return repository.findById(employeeId);
    }

    public List<LeaveRecord> getLeaveHistory(String employeeId) {
        return repository.getLeaveRecordsByEmployee(employeeId);
    }

    public List<LeaveRecord> getAllLeaveRecords() {
        return repository.getAllLeaveRecords();
    }
}
