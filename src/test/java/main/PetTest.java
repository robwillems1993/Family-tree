package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {
    private Pet dog;
    private Person owner;

    //Arrange
    @BeforeEach
    void setUp() {
        //Arrange
        owner = new Person("Rob", "Willemsen", "male", 15);
        dog = new Pet("Boris", 10, "Bulldog");
    }

    @Test
    void getName() {
        //Assert
        assertEquals("Boris", dog.getName());
    }

    @Test
    void setName() {
        //Act
        dog.setName("Japie");

        //Assert
        assertEquals("Japie", dog.getName());
    }

    @Test
    void getOwner() {
        //Act
        dog.setOwner(owner);

        //Assert
        assertEquals(owner, dog.getOwner());
    }

    @Test
    void setOwner() {
        //Act
        dog.setOwner(owner);

        //Arrange
        assertEquals(owner, dog.getOwner());
    }
}