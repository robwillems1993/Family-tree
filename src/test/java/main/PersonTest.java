package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonTest {
    private Person person;
    private Person mother;
    private Person father;
    private Person child;
    private Person sibling;
    private Person sibling2;
    private Pet pet;

    @BeforeEach
    void setup(){
        //Arrange
        person = new Person ("Robbie", "Willo", "male", 288);
        mother = new Person("Marie", "Bongers", "female", 61);
        father = new Person("Ton", "Willemsen", "male", 61);
        child = new Person("Rob", "Willemsen", "male", 28);
        sibling = new Person("Anke", "Willemsen", "female", 26);
        sibling2 = new Person("Elle", "Willemsen", "female", 25);
    }


    @Test
    void addParents() {
        //Act
        child.addParents(mother, father);

        //Assert
        assertEquals(mother, child.getMother());
        assertEquals(father, child.getFather());
    }

    @Test
    void addChild() {
        //Act
        mother.addChild(child);

        //Assert
        assertTrue(mother.getChildren().contains(child));
    }

    @Test
    void addPet() {
        //Act
        person.addPet(pet);

        //Assert
        assertTrue(person.getPets().contains(pet));
    }

    @Test
    void addSibling() {
        //Act
        person.addSibling(sibling);

        //Assert
        assertTrue(person.getSiblings().contains(sibling));
    }

    @Test
    void getGrandChildren() {
        //Arrange
        Person grandParent = new Person("Marietje", "Willemsen", "female", 70);
        Person parent = new Person("Joepie", "Willemsen", "male", 40);
        Person grandChild = new Person("Joostje", "Willemsen", "male", 2);

        grandParent.addChild(parent);
        parent.addChild(grandChild);

        //Act
        List<Person> grandChildren = grandParent.getGrandChildren();

        //Assert
        assertEquals(1,  grandChildren.size());
        assertTrue(grandChildren.contains(grandChild));
    }

    @Test
    void getPetsFromGrandChildrenTest() {
        //Arrange
        Person grandParent = new Person("Marietje", "Willemsen", "female", 70);
        Person parent = new Person("Joepie", "Willemsen", "male", 40);
        Person grandChild = new Person("Joostje", "Willemsen", "male", 2);
        Pet dog1 = new Pet("Julo", 15, "Golden Retriever");
        Pet dog2 = new Pet("Juan", 13, "Golden Retriever");
        Pet cat1 = new Pet("Tosti", 2, "Siamees");

        //Act
        grandParent.addChild(parent);
        parent.addChild(grandChild);

        grandChild.addPet(dog1);
        grandChild.addPet(dog2);
        parent.addPet(cat1);

        //Assert
        assertEquals(2, grandParent.getPetsFromGrandChildren().size());
    }

    @Test
    void getNiecesFromPerson() {
        //Arrange
        Person person = new Person ("Robbie", "Willo", "male", 288);
        Person person1 = new Person ("Robbie1", "Willo", "male", 288);
        Person person2 = new Person ("Robbie2", "Willo", "male", 288);
        Person person3 = new Person ("Robbie3", "Willo", "male", 288);
        Person person4 = new Person ("Robbie4", "Willo", "male", 288);

        Person mother = new Person("Marie", "Bongers", "female", 61);
        Person father = new Person("Ton", "Willemsen", "male", 61);

        Person niece = new Person("Anke0", "Willemsen", "female", 26);
        Person niece1 = new Person("Elle1", "Willemsen", "female", 25);
        Person niece2 = new Person("Anke2", "Willemsen", "female", 26);
        Person niece3 = new Person("Elle3", "Willemsen", "female", 25);
        Person niece4 = new Person("Anke4", "Willemsen", "female", 26);
        Person niece5 = new Person("Elle5", "Willemsen", "female", 25);
        Person nephew = new Person("Jonney", "Willemsen", "male", 26);
        Person nephew1 = new Person("Bobby", "Willemsen", "male", 25);

        Person grandMother = new Person("Marietje", "Willemsen", "female", 70);
        Person grandFather = new Person("Peter", "Willemsen", "female", 70);
        Person grandMother2 = new Person("Marietje", "Willemsen", "female", 70);
        Person grandFather2 = new Person("Peter", "Willemsen", "female", 70);

        //Act
        father.addChild(person);
        mother.addChild(person);

        grandMother.addChild(father);
        grandFather.addChild(father);

        grandMother.addChild(person1);
        grandFather.addChild(person1);

        grandMother.addChild(person2);
        grandFather.addChild(person2);

        person1.addChild(niece);
        person1.addChild(niece1);

        person2.addChild(niece2);
        person2.addChild(niece3);


        grandMother2.addChild(mother);
        grandFather2.addChild(mother);

        grandMother2.addChild(person3);
        grandFather2.addChild(person3);

        grandMother2.addChild(person4);
        grandFather2.addChild(person4);

        person3.addChild(niece4);
        person3.addChild(niece5);

        person3.addChild(nephew);
        person3.addChild(nephew1);

        //Assert
        List<Person> persons = person.getNiecesFromPerson(grandMother, grandFather, grandMother2, grandFather2);
        assertEquals(6, persons.size());
    }
}
