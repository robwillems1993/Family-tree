package main;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class Person {
    String name;
    String middleName;
    String lastName;
    String sex;
    int age;
    Person mother;
    Person father;
    List<Person> siblings = new ArrayList<>();
    List<Person> children = new ArrayList<>();
    List<Pet> pets = new ArrayList<>();

    public Person(String name, String lastName, String sex, int age) {
        this.name = name;
        this.lastName = lastName;
        this.sex = sex;
        this.age = age;
    }

    public Person(String name, String middleName, String lastName, String sex, int age) {
        this.name = name;
        this.middleName = middleName;
        this.lastName = lastName;
        this.sex = sex;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Person getMother() {
        return mother;
    }

    public void setMother(Person mother) {
        this.mother = mother;
    }

    public Person getFather() {
        return father;
    }

    public void setFather(Person father) {
        this.father = father;
    }

    public List<Person> getSiblings() {
        return siblings;
    }

    public void setSiblings(List<Person> siblings) {
        this.siblings = siblings;
    }

    public List<Person> getChildren() {
        return children;
    }

    public void setChildren(List<Person> children) {
        this.children = children;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    public void addParents(Person mother, Person father) {
        this.mother = mother;
        this.father = father;

        if (mother != null) {
            if (mother.getChildren() == null) {
                mother.setChildren(new ArrayList<>());
            }
            mother.getChildren().add(this);
        }
        if (father != null) {
            if (father.getChildren() == null) {
                father.setChildren(new ArrayList<>());
            }
            father.getChildren().add(this);
        }

    }

    public void addChild(Person child) {
        this.children.add(child);

        if (this.getSex().equals("male")) {
            child.addParents(null, father);
        } else if (this.getSex().equals("female")) {
            child.addParents(mother, null);
        }
    }

    public void addPet(Pet pet) {
        this.pets.add(pet);
    }

    public void addSibling(Person sibling) {
        this.siblings.add(sibling);

        sibling.getSiblings().add(this);
    }

    public List<Person> getGrandChildren() {
        List<Person> grandChildren = new ArrayList<>();

        for (Person child : this.children) {
            grandChildren.addAll(child.getChildren());
        }

        return grandChildren;
    }

    public List<Pet> getPetsFromGrandChildren() {
        List<Person> grandChildren = getGrandChildren();
        List<Pet> petsFromGrandChildren = new ArrayList<>();

        for (Person grandChild : grandChildren) {
            petsFromGrandChildren.addAll(grandChild.getPets());
        }

        return petsFromGrandChildren;
    }

    public List<Person> getNiecesFromPerson(Person grandMother, Person grandFather, Person grandMother2, Person grandFather2) {
        List<Person> niecesFromPerson = new ArrayList<>();

        LinkedHashSet<Person> niblings = new LinkedHashSet<>();

        niblings.addAll(grandFather.getGrandChildren());
        niblings.addAll(grandMother.getGrandChildren());
        niblings.addAll(grandMother2.getGrandChildren());
        niblings.addAll(grandFather2.getGrandChildren());

        for (Person nibling : niblings) {
            if (nibling.getSex().equals("female")) {
                niecesFromPerson.add(nibling);
            }
        }
        if(niecesFromPerson.isEmpty()){
            System.out.println("LEEG");
        }
        return niecesFromPerson;
    }
}
