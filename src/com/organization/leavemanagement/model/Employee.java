package com.organization.leavemanagement.model;

public class Employee {
    private String employeeId;
    private String name;
    private int leaveBalance;
    private int totalLeaveUsedThisYear;

    public Employee(String employeeId, String name, int leaveBalance) {
        this.employeeId = employeeId;
        this.name = name;
        this.leaveBalance = leaveBalance;
        this.totalLeaveUsedThisYear = 0;
    }

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public int getLeaveBalance() { return leaveBalance; }
    public int getTotalLeaveUsedThisYear() { return totalLeaveUsedThisYear; }

    public void setLeaveBalance(int leaveBalance) { this.leaveBalance = leaveBalance; }
    public void setTotalLeaveUsedThisYear(int total) { this.totalLeaveUsedThisYear = total; }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId='" + employeeId + '\'' +
                ", name='" + name + '\'' +
                ", leaveBalance=" + leaveBalance +
                ", totalLeaveUsedThisYear=" + totalLeaveUsedThisYear +
                '}';
    }

}
