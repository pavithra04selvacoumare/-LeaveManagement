package com.organization.leavemanagement.main;
import com.organization.leavemanagement.exception.EmployeeNotFoundException;
import com.organization.leavemanagement.exception.InsufficientLeaveBalanceException;
import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRecord;
import com.organization.leavemanagement.model.LeaveRequest;
import com.organization.leavemanagement.model.LeaveType;
import com.organization.leavemanagement.repository.EmployeeRepository;
import com.organization.leavemanagement.service.LeaveService;

import java.time.LocalDate;
import java.util.List;

/*
 * MAIN LAYER:
 * - This is the ONLY layer that catches exceptions
 * - Displays appropriate messages to user
 * - Orchestrates the application flow
 */

public class MainApp {
    public static void main(String[] args) {

        // ── Setup ──────────────────────────────────────────────
        EmployeeRepository repository = new EmployeeRepository();
        LeaveService leaveService = new LeaveService(repository);

        // Add sample employees
        repository.addEmployee(new Employee("E001", "Alice Johnson", 15));
        repository.addEmployee(new Employee("E002", "Bob Smith", 10));
        repository.addEmployee(new Employee("E003", "Carol White", 8));

        System.out.println("========================================");
        System.out.println("   LEAVE MANAGEMENT SYSTEM - DAY 1");
        System.out.println("========================================\n");

        // ── Test Case 1: Valid Casual Leave ────────────────────
        System.out.println("TEST 1: Valid Casual Leave for Alice");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E001", LeaveType.CASUAL, 3, "Family function", LocalDate.now()));

        // ── Test Case 2: Valid Sick Leave ──────────────────────
        System.out.println("\nTEST 2: Valid Sick Leave for Bob");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E002", LeaveType.SICK, 5, "High fever and rest", LocalDate.now()));

        // ── Test Case 3: Sick Leave exceeding 5 days ──────────
        System.out.println("\nTEST 3: Sick Leave > 5 days (should FAIL)");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E003", LeaveType.SICK, 6, "Surgery recovery", LocalDate.now()));

        // ── Test Case 4: Employee not found ───────────────────
        System.out.println("\nTEST 4: Non-existent Employee (should FAIL)");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E999", LeaveType.EARNED, 2, "Vacation", LocalDate.now()));

        // ── Test Case 5: Insufficient Balance ─────────────────
        System.out.println("\nTEST 5: Exceeding Leave Balance for Carol (should FAIL)");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E003", LeaveType.EARNED, 10, "Long vacation", LocalDate.now()));

        // ── Test Case 6: Annual limit of 20 days ──────────────
        System.out.println("\nTEST 6: Annual Leave Limit - Alice applies 18 more days (should FAIL)");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E001", LeaveType.EARNED, 18, "Extended leave", LocalDate.now()));

        // ── Test Case 7: Blank reason ──────────────────────────
        System.out.println("\nTEST 7: Blank Reason (should FAIL)");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E002", LeaveType.CASUAL, 1, "   ", LocalDate.now()));

        // ── Test Case 8: Zero days ─────────────────────────────
        System.out.println("\nTEST 8: Zero Days Requested (should FAIL)");
        applyLeaveRequest(leaveService, new LeaveRequest(
                "E002", LeaveType.CASUAL, 0, "Short leave", LocalDate.now()));

        // ── Summary ────────────────────────────────────────────
        System.out.println("\n========================================");
        System.out.println("           LEAVE RECORDS SUMMARY");
        System.out.println("========================================");

        displayEmployeeStatus(leaveService, "E001");
        displayEmployeeStatus(leaveService, "E002");
        displayEmployeeStatus(leaveService, "E003");
    }

    // Helper method: applies leave and handles all exceptions
    private static void applyLeaveRequest(LeaveService leaveService, LeaveRequest request) {
        try {
            leaveService.applyLeave(request);
            System.out.println("✅ SUCCESS: Leave APPROVED for Employee ID: "
                    + request.getEmployeeId()
                    + " | Days: " + request.getNumberOfDays()
                    + " | Type: " + request.getLeaveType());
        } catch (InvalidLeaveRequestException e) {
            System.out.println("❌ INVALID REQUEST: " + e.getMessage());
        } catch (InsufficientLeaveBalanceException e) {
            System.out.println("❌ INSUFFICIENT BALANCE: " + e.getMessage());
        } catch (EmployeeNotFoundException e) {
            System.out.println("❌ EMPLOYEE NOT FOUND: " + e.getMessage());
        }
    }

    // Helper method: displays employee status and leave history
    private static void displayEmployeeStatus(LeaveService leaveService, String employeeId) {
        try {
            Employee emp = leaveService.getEmployee(employeeId);
            System.out.println("\nEmployee : " + emp.getName() + " (" + emp.getEmployeeId() + ")");
            System.out.println("  Remaining Balance     : " + emp.getLeaveBalance() + " days");
            System.out.println("  Total Used This Year  : " + emp.getTotalLeaveUsedThisYear() + " days");

            List<LeaveRecord> records = leaveService.getLeaveHistory(employeeId);
            if (records.isEmpty()) {
                System.out.println("  Leave History         : No approved leaves.");
            } else {
                System.out.println("  Leave History:");
                for (LeaveRecord r : records) {
                    System.out.println("    → " + r.getLeaveType()
                            + " | " + r.getNumberOfDays() + " days"
                            + " | " + r.getRequestDate()
                            + " | " + r.getStatus());
                }
            }
        } catch (EmployeeNotFoundException e) {
            System.out.println("❌ EMPLOYEE NOT FOUND: " + e.getMessage());
        }
    }

}
