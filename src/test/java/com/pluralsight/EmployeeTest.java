package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {
    @Test
    public void punchIn_EmployeeDidNotStartShift_StartTimeWillBeAt8AM(){
        //Arrange
        Employee john = new Employee(1,"John","FrontDesk",20.0);
        double startTime = 8.00;
        //Act
        john.punchIn(8);
        //Assert
        assertEquals(startTime, john.getStartTime());
    }
    @Test
    public void punchOut_EmployeeStartedAt8AMAndEndAt20PM_HoursWorkedWillBe12Hours(){
        //Arrange
        Employee john = new Employee(1,"John","FrontDesk",20.0);
        double hoursWorked = 12.00;
        john.punchIn(8);
        //Act
        john.punchOut(20);
        //Assert
        assertEquals(hoursWorked, john.getHoursWorked());
    }

}