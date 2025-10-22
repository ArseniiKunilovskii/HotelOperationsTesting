package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {
    @Test
    public void checkIn_RoomIsAvailable_WillBeOccupiedAndDirty(){
        //Arrange
        Room room1 = new Room(2,150);
        boolean isDirty = true;
        boolean isOccupied = true;
        //Act
        room1.checkIn();
        //Assert
        assertEquals(isDirty, room1.isDirty());
        assertEquals(isOccupied, room1.isOccupied());
    }
    @Test
    public void checkIn_RoomWasOccupied_WillBeNotOccupiedAndDirty(){
        //Arrange
        Room room1 = new Room(2,150);
        room1.checkIn();
        room1.checkout();
        //Act
        room1.checkIn();
        //Assert
        assertTrue(room1.isDirty());
        assertFalse(room1.isOccupied());
    }
    @Test
    public void chechout_RoomIsOccupied_WillBeNotOccupiedAndDirty(){
        //Arrange
        Room room1 = new Room(2,150);
        room1.checkIn();
        //Act
        room1.checkout();
        //Assert
        assertTrue(room1.isDirty());
        assertFalse(room1.isOccupied());
    }
    @Test
    public void CleanRoom_RoomIsNotOccupiedButDirty_WillBeNotOccupiedAndNotDirty(){
        //Arrange
        Room room1 = new Room(2,150);
        room1.checkIn();
        room1.checkout();
        //Act
        room1.cleanRoom();
        //Assert
        assertFalse(room1.isDirty());
        assertFalse(room1.isOccupied());
    }


}